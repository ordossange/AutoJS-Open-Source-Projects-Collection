/*
 * Izuki USB HID: the BLE board's control protocol v3 over a USB cable.
 *
 * The phone sees one composite USB device: a CDC serial port that the Izuki JS
 * app opens as the control channel, and a HID touchscreen + keyboard that
 * Android drives like real hardware. Boot result goes to UART0 (115200).
 */
#include "esp_log.h"

#include "izuki_input.h"
#include "izuki_proto.h"
#include "izuki_usb.h"

static const char *TAG = "izuki";

void app_main(void)
{
    ESP_LOGI(TAG, "Izuki USB HID fw=%s protocol v%d", IZUKI_FW_VERSION, IZUKI_PROTOCOL_VERSION);
    izuki_input_init();
    esp_err_t err = izuki_usb_start();
    if (err != ESP_OK) {
        ESP_LOGE(TAG, "FATAL USB start failed: %s", esp_err_to_name(err));
        return;
    }
    ESP_LOGI(TAG, "Izuki USB HID fw=%s ready", IZUKI_FW_VERSION);
}
