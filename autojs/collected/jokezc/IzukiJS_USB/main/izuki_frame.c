#include <string.h>

#include "izuki_frame.h"

enum { ST_SOF = 0, ST_LEN0, ST_LEN1, ST_DATA, ST_CRC };

uint8_t izuki_frame_crc8(uint8_t crc, const uint8_t *data, size_t len)
{
    for (size_t i = 0; i < len; i++) {
        crc ^= data[i];
        for (int bit = 0; bit < 8; bit++) {
            crc = (uint8_t)((crc & 0x80) ? (crc << 1) ^ 0x07 : (crc << 1));
        }
    }
    return crc;
}

size_t izuki_frame_encode(const uint8_t *payload, uint16_t len, uint8_t *out, size_t out_cap)
{
    if (payload == NULL || out == NULL || len == 0 || len > IZUKI_MAX_FRAME ||
        out_cap < (size_t)len + IZUKI_FRAME_OVERHEAD) {
        return 0;
    }
    out[0] = IZUKI_FRAME_SOF;
    izuki_wr_u16(&out[1], len);
    memcpy(&out[3], payload, len);
    out[3 + len] = izuki_frame_crc8(0, &out[1], (size_t)len + 2);
    return (size_t)len + IZUKI_FRAME_OVERHEAD;
}

void izuki_frame_reset(izuki_frame_decoder_t *d)
{
    d->state = ST_SOF;
    d->len = 0;
    d->got = 0;
}

izuki_frame_result_t izuki_frame_feed(izuki_frame_decoder_t *d, uint8_t byte, uint32_t now_ms)
{
    izuki_frame_result_t result = IZUKI_FRAME_NONE;
    if (d->state != ST_SOF && (uint32_t)(now_ms - d->last_ms) > IZUKI_FRAME_GAP_MS) {
        izuki_frame_reset(d);
        d->frames_bad++;
        result = IZUKI_FRAME_TIMEOUT;
    }
    d->last_ms = now_ms;

    switch (d->state) {
    case ST_SOF:
        if (byte == IZUKI_FRAME_SOF) {
            d->state = ST_LEN0;
        } else {
            d->bytes_skipped++;
        }
        return result;
    case ST_LEN0:
        d->len = byte;
        d->state = ST_LEN1;
        return result;
    case ST_LEN1:
        d->len = (uint16_t)(d->len | ((uint16_t)byte << 8));
        if (d->len == 0 || d->len > IZUKI_MAX_FRAME) {
            izuki_frame_reset(d);
            d->frames_bad++;
            return IZUKI_FRAME_BAD_LENGTH;
        }
        d->got = 0;
        d->state = ST_DATA;
        return result;
    case ST_DATA:
        d->payload[d->got++] = byte;
        if (d->got == d->len) d->state = ST_CRC;
        return result;
    case ST_CRC: {
        uint8_t hdr[2];
        izuki_wr_u16(hdr, d->len);
        uint8_t crc = izuki_frame_crc8(izuki_frame_crc8(0, hdr, 2), d->payload, d->len);
        d->state = ST_SOF;
        if (crc != byte) {
            d->frames_bad++;
            return IZUKI_FRAME_BAD_CRC;
        }
        d->frames_ok++;
        return IZUKI_FRAME_OK;
    }
    default:
        izuki_frame_reset(d);
        return result;
    }
}
