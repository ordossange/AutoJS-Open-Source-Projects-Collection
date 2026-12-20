/*
 * Control-frame worker: parses App commands and injects HID reports
 * (touch digitizer + keyboard) through the transport in izuki_link.h.
 *
 * Derived from BUGJI/IzukiJS_HID (MIT License, Copyright (c) 2026 BUGJI);
 * see LICENSES/IzukiJS_HID-MIT.txt. Adapted for the USB transport: only the
 * transport calls differ (izuki_link.h instead of esp_hidd + izuki_ble).
 */
#ifndef IZUKI_INPUT_H_
#define IZUKI_INPUT_H_

#include <stdint.h>
#include <stdbool.h>

void izuki_input_init(void);

/* Enqueue a control frame, or handle PING/STOP immediately. Non-blocking.
 * False means invalid/oversized frame or a full queue; never silent truncation. */
bool izuki_input_feed(const uint8_t *frame, uint16_t len);

/* Worker-only ACK after the explicit handshake session barrier has completed. */
void izuki_input_send_handshake_ack(void);

/* Send an EVT_STATUS frame describing the current HID readiness. */
void izuki_input_send_status(void);

/* Cancel the current execution generation and queued actions. The worker owns
 * state cleanup and sends neutral touch/keyboard reports before new input. */
void izuki_input_reset(void);

#endif /* IZUKI_INPUT_H_ */
