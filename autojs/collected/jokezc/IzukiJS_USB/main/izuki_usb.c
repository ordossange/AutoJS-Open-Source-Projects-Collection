/*
 * USB transport for the Izuki control protocol v3.
 *
 * Composite device 303a:4004 "Izuki USB HID":
 *   interface 0/1  CDC ACM   control channel; frames per izuki_frame.h
 *   interface 2    HID       the BLE board's report map (touch + keyboard)
 *
 * Threads:
 *   TinyUSB task   USB callbacks. Only copies RX bytes into a stream buffer,
 *                  tracks DTR and raises flags; never blocks.
 *   izuki_usb_rx   decodes frames and hands them to izuki_input_feed().
 *   izuki_input    the worker in izuki_input.c; sends HID reports and events.
 *
 * Session rules (same intent as the BLE board's disconnect handling):
 *   DTR drop, bus reset, unplug or suspend cancel the current input epoch, so
 *   the worker lifts any touch / key before running anything new, and the
 *   receive side drops whatever bytes the old session left behind.
 */
#include <stdatomic.h>
#include <stdio.h>
#include <string.h>

#include "freertos/FreeRTOS.h"
#include "freertos/semphr.h"
#include "freertos/stream_buffer.h"
#include "freertos/task.h"

#include "esp_log.h"
#include "esp_mac.h"
#include "esp_timer.h"

#include "tinyusb.h"
#include "tusb_cdc_acm.h"
#include "device/dcd.h"

#include "izuki_frame.h"
#include "izuki_input.h"
#include "izuki_link.h"
#include "izuki_proto.h"
#include "izuki_report_map.h"
#include "izuki_usb.h"

static const char *TAG = "izuki_usb";

#define IZUKI_USB_VID      0x303A
#define IZUKI_USB_PID      0x4004
#define IZUKI_USB_PRODUCT  "Izuki USB HID"
/* The app reads the firmware version from this interface string. */
#define IZUKI_USB_CDC_NAME "Izuki Control fw=" IZUKI_FW_VERSION
#define IZUKI_USB_HID_NAME "Izuki HID"

#define IZUKI_USB_CDC       TINYUSB_CDC_ACM_0
#define IZUKI_USB_EP_NOTIF  0x81
#define IZUKI_USB_EP_OUT    0x02
#define IZUKI_USB_EP_IN     0x82
#define IZUKI_USB_EP_HID    0x83
#define IZUKI_USB_HID_EP_SIZE 16

/* A report waits at most this long for the previous one to leave the HID
 * endpoint (the host polls every 1 ms). Longer means the phone is not reading
 * the HID interface: the worker reports IZUKI_ERR_INPUT_SET to the app. */
#define IZUKI_USB_REPORT_WAIT_MS 50
/* An event waits at most this long for CDC TX space, then is dropped whole. */
#define IZUKI_USB_EVENT_WAIT_MS  20

#define IZUKI_USB_RX_BUFFER   2048
#define IZUKI_USB_RX_STACK    4096
#define IZUKI_USB_RX_PRIO     5
#define IZUKI_USB_RX_POLL_MS  10

enum { ITF_CDC = 0, ITF_CDC_DATA, ITF_HID, ITF_TOTAL };
enum { STR_LANG = 0, STR_MANUFACTURER, STR_PRODUCT, STR_SERIAL, STR_CDC, STR_HID, STR_COUNT };

#define IZUKI_USB_CONFIG_LEN (TUD_CONFIG_DESC_LEN + TUD_CDC_DESC_LEN + TUD_HID_DESC_LEN)

static const tusb_desc_device_t s_device_desc = {
    .bLength = sizeof(tusb_desc_device_t),
    .bDescriptorType = TUSB_DESC_DEVICE,
    .bcdUSB = 0x0200,
    /* IAD composite: required for CDC next to another class. */
    .bDeviceClass = TUSB_CLASS_MISC,
    .bDeviceSubClass = MISC_SUBCLASS_COMMON,
    .bDeviceProtocol = MISC_PROTOCOL_IAD,
    .bMaxPacketSize0 = CFG_TUD_ENDPOINT0_SIZE,
    .idVendor = IZUKI_USB_VID,
    .idProduct = IZUKI_USB_PID,
    .bcdDevice = IZUKI_FW_BCD,
    .iManufacturer = STR_MANUFACTURER,
    .iProduct = STR_PRODUCT,
    .iSerialNumber = STR_SERIAL,
    .bNumConfigurations = 1,
};

static const uint8_t s_config_desc[] = {
    TUD_CONFIG_DESCRIPTOR(1, ITF_TOTAL, 0, IZUKI_USB_CONFIG_LEN, 0, 100),
    TUD_CDC_DESCRIPTOR(ITF_CDC, STR_CDC, IZUKI_USB_EP_NOTIF, 8, IZUKI_USB_EP_OUT,
                       IZUKI_USB_EP_IN, 64),
    TUD_HID_DESCRIPTOR(ITF_HID, STR_HID, HID_ITF_PROTOCOL_NONE, sizeof(izuki_report_map),
                       IZUKI_USB_EP_HID, IZUKI_USB_HID_EP_SIZE, 1),
};

_Static_assert(sizeof(s_config_desc) == IZUKI_USB_CONFIG_LEN, "configuration length");
_Static_assert(sizeof(IZUKI_USB_CDC_NAME) <= 32, "interface string stays short");

static char s_serial[13];
static const char *s_strings[STR_COUNT] = {
    [STR_LANG] = (const char[]){0x09, 0x04},
    [STR_MANUFACTURER] = "Izuki",
    [STR_PRODUCT] = IZUKI_USB_PRODUCT,
    [STR_SERIAL] = s_serial,
    [STR_CDC] = IZUKI_USB_CDC_NAME,
    [STR_HID] = IZUKI_USB_HID_NAME,
};

static StreamBufferHandle_t s_rx;
static SemaphoreHandle_t s_tx_lock;
static atomic_bool s_dtr;
/* Set by USB callbacks, consumed by the RX task: drop stale input. */
static atomic_bool s_resync;
/* Set from the TinyUSB event hook (may run in an ISR). */
static atomic_bool s_bus_event;
static atomic_uint s_rx_overflow;
static izuki_frame_decoder_t s_decoder;

/* ---- izuki_link.h ------------------------------------------------------- */

bool izuki_link_up(void)
{
    return tud_mounted() && !tud_suspended();
}

bool izuki_link_secure(void)
{
    return izuki_link_up();
}

bool izuki_link_hid_ready(void)
{
    return izuki_link_up();
}

bool izuki_link_app_ready(void)
{
    return izuki_link_up() && atomic_load(&s_dtr);
}

esp_err_t izuki_link_report(uint8_t report_id, const uint8_t *data, size_t len)
{
    const int64_t deadline = esp_timer_get_time() + (int64_t)IZUKI_USB_REPORT_WAIT_MS * 1000;
    while (!tud_hid_ready()) {
        if (!izuki_link_up()) return ESP_ERR_INVALID_STATE;
        if (esp_timer_get_time() >= deadline) return ESP_ERR_TIMEOUT;
        vTaskDelay(1);
    }
    return tud_hid_report(report_id, data, (uint16_t)len) ? ESP_OK : ESP_FAIL;
}

int izuki_link_notify(const uint8_t *data, uint16_t len)
{
    uint8_t framed[IZUKI_MAX_FRAME + IZUKI_FRAME_OVERHEAD];
    const size_t size = izuki_frame_encode(data, len, framed, sizeof(framed));
    if (size == 0 || !izuki_link_app_ready()) return -1;

    int rc = -1;
    xSemaphoreTake(s_tx_lock, portMAX_DELAY);
    /* Never queue part of a frame: wait for room, else drop it whole. */
    const int64_t deadline = esp_timer_get_time() + (int64_t)IZUKI_USB_EVENT_WAIT_MS * 1000;
    while (tud_cdc_n_write_available(IZUKI_USB_CDC) < size && izuki_link_app_ready() &&
           esp_timer_get_time() < deadline) {
        tud_cdc_n_write_flush(IZUKI_USB_CDC);
        vTaskDelay(1);
    }
    if (tud_cdc_n_write_available(IZUKI_USB_CDC) >= size && izuki_link_app_ready()) {
        if (tinyusb_cdcacm_write_queue(IZUKI_USB_CDC, framed, size) == size) {
            /* Non-blocking: TinyUSB sends any rest when the IN transfer ends. */
            tinyusb_cdcacm_write_flush(IZUKI_USB_CDC, 0);
            rc = 0;
        }
    }
    xSemaphoreGive(s_tx_lock);
    if (rc != 0) ESP_LOGW(TAG, "event 0x%02x dropped (%u bytes)", data[0], (unsigned)size);
    return rc;
}

/* ---- TinyUSB callbacks -------------------------------------------------- */

uint8_t const *tud_hid_descriptor_report_cb(uint8_t instance)
{
    (void)instance;
    return izuki_report_map;
}

uint16_t tud_hid_get_report_cb(uint8_t instance, uint8_t report_id, hid_report_type_t report_type,
                               uint8_t *buffer, uint16_t reqlen)
{
    (void)instance;
    /* hid-multitouch reads Contact Count Maximum (feature, report id 1). */
    if (report_id == IZUKI_REPORT_ID_TOUCH && report_type == HID_REPORT_TYPE_FEATURE && reqlen >= 1) {
        buffer[0] = 1;
        return 1;
    }
    return 0;
}

void tud_hid_set_report_cb(uint8_t instance, uint8_t report_id, hid_report_type_t report_type,
                           uint8_t const *buffer, uint16_t bufsize)
{
    (void)instance;
    (void)report_id;
    (void)report_type;
    (void)buffer;
    (void)bufsize;
}

void tud_event_hook_cb(uint8_t rhport, uint32_t eventid, bool in_isr)
{
    (void)rhport;
    (void)in_isr;
    if (eventid == DCD_EVENT_BUS_RESET || eventid == DCD_EVENT_UNPLUGGED ||
        eventid == DCD_EVENT_SUSPEND) {
        atomic_store(&s_bus_event, true);
    }
}

void tud_mount_cb(void)
{
    ESP_LOGI(TAG, "USB configured by host");
}

void tud_umount_cb(void)
{
    ESP_LOGI(TAG, "USB unmounted");
}

static void cdc_rx_cb(int itf, cdcacm_event_t *event)
{
    (void)event;
    uint8_t buf[64];
    size_t got = 0;
    while (tinyusb_cdcacm_read(itf, buf, sizeof(buf), &got) == ESP_OK && got > 0) {
        size_t sent = xStreamBufferSend(s_rx, buf, got, 0);
        if (sent < got) atomic_fetch_add(&s_rx_overflow, (unsigned)(got - sent));
        if (got < sizeof(buf)) break;
    }
}

static void cdc_line_state_cb(int itf, cdcacm_event_t *event)
{
    const bool dtr = event->line_state_changed_data.dtr;
    const bool was = atomic_exchange(&s_dtr, dtr);
    if (dtr == was) return;
    ESP_LOGI(TAG, "app %s the control channel (DTR=%d)", dtr ? "opened" : "closed", dtr ? 1 : 0);
    /* Either way a session ended or begins: cancel the old one's input. */
    izuki_input_reset();
    atomic_store(&s_resync, true);
    if (dtr) tud_cdc_n_write_clear((uint8_t)itf);
}

/* ---- RX task ------------------------------------------------------------ */

static void drain_rx(void)
{
    uint8_t scrap[64];
    while (xStreamBufferReceive(s_rx, scrap, sizeof(scrap), 0) > 0) {
    }
    izuki_frame_reset(&s_decoder);
}

static void rx_task(void *arg)
{
    (void)arg;
    uint8_t buf[64];
    while (1) {
        if (atomic_exchange(&s_bus_event, false)) {
            if (atomic_exchange(&s_dtr, false)) {
                ESP_LOGI(TAG, "bus reset / unplug / suspend: session closed");
            }
            izuki_input_reset();
            drain_rx();
        }
        if (atomic_exchange(&s_resync, false)) drain_rx();
        unsigned lost = atomic_exchange(&s_rx_overflow, 0);
        if (lost) ESP_LOGW(TAG, "CDC RX overflow: %u bytes lost", lost);

        size_t n = xStreamBufferReceive(s_rx, buf, sizeof(buf), pdMS_TO_TICKS(IZUKI_USB_RX_POLL_MS));
        if (n == 0 || !atomic_load(&s_dtr)) continue;
        const uint32_t now_ms = (uint32_t)(esp_timer_get_time() / 1000);
        for (size_t i = 0; i < n; i++) {
            switch (izuki_frame_feed(&s_decoder, buf[i], now_ms)) {
            case IZUKI_FRAME_OK:
                if (!izuki_input_feed(s_decoder.payload, s_decoder.len)) {
                    ESP_LOGW(TAG, "frame 0x%02x (%u bytes) rejected", s_decoder.payload[0],
                             s_decoder.len);
                }
                break;
            case IZUKI_FRAME_BAD_LENGTH:
                ESP_LOGW(TAG, "frame dropped: bad length");
                break;
            case IZUKI_FRAME_BAD_CRC:
                ESP_LOGW(TAG, "frame dropped: bad CRC");
                break;
            case IZUKI_FRAME_TIMEOUT:
                ESP_LOGW(TAG, "partial frame dropped after %u ms gap", IZUKI_FRAME_GAP_MS);
                break;
            default:
                break;
            }
        }
    }
}

/* ---- start -------------------------------------------------------------- */

esp_err_t izuki_usb_start(void)
{
    uint8_t mac[6] = {0};
    esp_err_t err = esp_efuse_mac_get_default(mac);
    if (err != ESP_OK) return err;
    snprintf(s_serial, sizeof(s_serial), "%02X%02X%02X%02X%02X%02X", mac[0], mac[1], mac[2],
             mac[3], mac[4], mac[5]);

    s_rx = xStreamBufferCreate(IZUKI_USB_RX_BUFFER, 1);
    s_tx_lock = xSemaphoreCreateMutex();
    if (s_rx == NULL || s_tx_lock == NULL) return ESP_ERR_NO_MEM;
    izuki_frame_reset(&s_decoder);

    const tinyusb_config_t tusb_cfg = {
        .device_descriptor = &s_device_desc,
        .string_descriptor = s_strings,
        .string_descriptor_count = STR_COUNT,
        .external_phy = false,
        .configuration_descriptor = s_config_desc,
    };
    err = tinyusb_driver_install(&tusb_cfg);
    if (err != ESP_OK) return err;

    const tinyusb_config_cdcacm_t acm_cfg = {
        .usb_dev = TINYUSB_USBDEV_0,
        .cdc_port = IZUKI_USB_CDC,
        .callback_rx = cdc_rx_cb,
        .callback_rx_wanted_char = NULL,
        .callback_line_state_changed = cdc_line_state_cb,
        .callback_line_coding_changed = NULL,
    };
    err = tusb_cdc_acm_init(&acm_cfg);
    if (err != ESP_OK) return err;

    if (xTaskCreate(rx_task, "izuki_usb_rx", IZUKI_USB_RX_STACK, NULL, IZUKI_USB_RX_PRIO, NULL) != pdPASS) {
        return ESP_ERR_NO_MEM;
    }
    ESP_LOGI(TAG, "USB %04x:%04x \"%s\" serial %s, %s", IZUKI_USB_VID, IZUKI_USB_PID,
             IZUKI_USB_PRODUCT, s_serial, IZUKI_USB_CDC_NAME);
    return ESP_OK;
}
