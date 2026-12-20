/*
 * Transport seen by izuki_input.c. The BLE board implements the same four
 * questions and two actions with NimBLE / esp_hidd; this board with TinyUSB.
 */
#ifndef IZUKI_LINK_H_
#define IZUKI_LINK_H_

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#include "esp_err.h"

/* Host link usable: USB configured and not suspended. */
bool izuki_link_up(void);
/* BLE: pairing/encryption done. USB: same as izuki_link_up(). */
bool izuki_link_secure(void);
/* The phone's HID host can receive input reports. */
bool izuki_link_hid_ready(void);
/* The app has the control channel open (USB: CDC DTR asserted). */
bool izuki_link_app_ready(void);

/* Send one HID input report (report id + data without the id byte). Waits a
 * short bounded time for the previous report to leave the endpoint. */
esp_err_t izuki_link_report(uint8_t report_id, const uint8_t *data, size_t len);

/* Send one protocol event to the app. Returns 0 when queued for sending. */
int izuki_link_notify(const uint8_t *data, uint16_t len);

#endif /* IZUKI_LINK_H_ */
