/*
 * USB CDC framing for the Izuki control protocol v3.
 *
 * A BLE GATT write carries exactly one control frame. USB CDC is a byte stream,
 * so every frame (App -> board command, board -> App event) is wrapped:
 *
 *   0xA5 | len:u16 LE (1..IZUKI_MAX_FRAME) | payload[len] | crc8
 *
 * crc8 is CRC-8/SMBUS (poly 0x07, init 0x00, no reflection) over the two
 * length bytes and the payload. A bad length, bad CRC or a frame that stops
 * arriving for IZUKI_FRAME_GAP_MS is dropped and the decoder hunts for the
 * next 0xA5, so a lost or corrupted byte costs one frame, never the stream.
 *
 * Pure C with no ESP-IDF dependency: compiled into host tests as is.
 */
#ifndef IZUKI_FRAME_H_
#define IZUKI_FRAME_H_

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#include "izuki_proto.h"

#define IZUKI_FRAME_SOF       0xA5
#define IZUKI_FRAME_OVERHEAD  4u   /* SOF + len(2) + crc */
#define IZUKI_FRAME_GAP_MS    100u /* max silence inside one frame */

typedef enum {
    IZUKI_FRAME_NONE = 0,   /* need more bytes */
    IZUKI_FRAME_OK,         /* a complete frame is in decoder->payload */
    IZUKI_FRAME_BAD_LENGTH, /* length 0 or above IZUKI_MAX_FRAME */
    IZUKI_FRAME_BAD_CRC,
    IZUKI_FRAME_TIMEOUT,    /* previous partial frame abandoned */
} izuki_frame_result_t;

typedef struct {
    uint8_t state;
    uint16_t len;
    uint16_t got;
    uint32_t last_ms;
    uint8_t payload[IZUKI_MAX_FRAME];
    /* Counters for diagnostics (EVT/ log). */
    uint32_t frames_ok;
    uint32_t frames_bad;
    uint32_t bytes_skipped;
} izuki_frame_decoder_t;

uint8_t izuki_frame_crc8(uint8_t crc, const uint8_t *data, size_t len);

/* Writes the framed bytes to out (capacity out_cap). Returns the framed size,
 * or 0 when len is 0 / above IZUKI_MAX_FRAME or out is too small. */
size_t izuki_frame_encode(const uint8_t *payload, uint16_t len, uint8_t *out, size_t out_cap);

void izuki_frame_reset(izuki_frame_decoder_t *d);

/* Feed one received byte at time now_ms. On IZUKI_FRAME_OK the payload and its
 * length (d->len) stay valid until the next call. A TIMEOUT result means the
 * stale partial frame was dropped *before* this byte, which was then consumed
 * as the possible start of a new frame. */
izuki_frame_result_t izuki_frame_feed(izuki_frame_decoder_t *d, uint8_t byte, uint32_t now_ms);

#endif /* IZUKI_FRAME_H_ */
