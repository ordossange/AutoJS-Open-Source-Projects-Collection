/*
 * HID report map shared with the BLE board, byte for byte: report id 1 =
 * single-contact multi-touch touchscreen, report id 2 = keyboard.
 *
 * Copied from BUGJI/IzukiJS_HID main/main.c (MIT License, Copyright (c) 2026
 * BUGJI); see LICENSES/IzukiJS_HID-MIT.txt. lab/tests/test_usb_hid_firmware.py
 * in the autojs workspace checks that both maps stay identical.
 *
 * Over USB, the Contact Count Maximum feature report (id 1) is answered by
 * tud_hid_get_report_cb in izuki_usb.c.
 */
#ifndef IZUKI_REPORT_MAP_H_
#define IZUKI_REPORT_MAP_H_

#include <stdint.h>

/*
 * HID report map: report id 1 = single-contact multi-touch touchscreen
 * (X/Y 0..32767), report id 2 = boot-style keyboard (6KRO + modifiers).
 */
static const uint8_t izuki_report_map[] = {
    /* ---- Multi-touch Touch Screen, Report ID 1 ----
     *
     * Android only treats a HID device as a *touchscreen* (not an indirect
     * touchpad whose pointer is parked at 0,0) when the kernel input device
     * carries INPUT_PROP_DIRECT. The Linux HID stack sets that property in two
     * mutually exclusive ways:
     *
     *   1. Generic hid-input sets it only for a single-touch "Pen" (0x02)
     *      application -- and only since ~v5.0. Kernels 4.x never set it.
     *   2. hid-multitouch sets it (INPUT_MT_DIRECT via input_mt_init_slots)
     *      for a "Touch Screen" (0x04) application as soon as a Contact
     *      Identifier (0x51) is present. That usage makes hid-core assign
     *      HID_GROUP_MULTITOUCH, which binds hid-multitouch on every kernel
     *      since v4.x.
     *
     * So we expose a single-contact multi-touch digitizer ("Touch Screen" +
     * Contact Identifier + Contact Count). One contact is plenty because the
     * firmware only ever drives one finger.
     *
     * IMPORTANT: Android caches the Report Map per bonded device, so after
     * this change the phone may still decode reports with the *previous*
     * 5-byte map (TipSwitch:1, X:16, Y:16) until it is unpaired. To stay
     * correct even in that case, X/Y are placed at exactly the same bit
     * offsets as the old map (X at byte 1, Y at byte 3); the Contact
     * Identifier / Contact Count bytes are appended after Y instead of being
     * inserted before it.
     *
     * Report layout (7 bytes):
     *   byte 0     Tip Switch (bit0)
     *   bytes 1-2  X (0..32767)
     *   bytes 3-4  Y (0..32767)
     *   byte 5     Contact Identifier (always 0)
     *   byte 6     Contact Count (0 or 1) */
    0x05, 0x0D,             /* Usage Page (Digitizers) */
    0x09, 0x04,             /* Usage (Touch Screen) -> INPUT_PROP_DIRECT */
    0xA1, 0x01,             /* Collection (Application) */
    0x85, 0x01,             /*   Report ID (1) */
    0x09, 0x22,             /*   Usage (Finger) */
    0xA1, 0x02,             /*   Collection (Logical) */
    0x09, 0x42,             /*     Usage (Tip Switch) */
    0x15, 0x00,             /*     Logical Minimum (0) */
    0x25, 0x01,             /*     Logical Maximum (1) */
    0x75, 0x01,             /*     Report Size (1) */
    0x95, 0x01,             /*     Report Count (1) */
    0x81, 0x02,             /*     Input (Data,Var,Abs) -> byte 0 bit 0 */
    0x75, 0x07,             /*     Report Size (7) */
    0x95, 0x01,             /*     Report Count (1) */
    0x81, 0x03,             /*     Input (Const) -> pad to 1 byte */
    0x05, 0x01,             /*     Usage Page (Generic Desktop) */
    0x09, 0x30,             /*     Usage (X) */
    0x09, 0x31,             /*     Usage (Y) */
    0x15, 0x00,             /*     Logical Minimum (0) */
    0x26, 0xFF, 0x7F,       /*     Logical Maximum (32767) */
    0x75, 0x10,             /*     Report Size (16) */
    0x95, 0x02,             /*     Report Count (2) */
    0x81, 0x02,             /*     Input (Data,Var,Abs) -> bytes 1-2 X, 3-4 Y */
    0x05, 0x0D,             /*     Usage Page (Digitizers) */
    0x09, 0x51,             /*     Usage (Contact Identifier) -> MT bind */
    0x15, 0x00,             /*     Logical Minimum (0) */
    0x25, 0x01,             /*     Logical Maximum (1) */
    0x75, 0x08,             /*     Report Size (8) */
    0x95, 0x01,             /*     Report Count (1) */
    0x81, 0x02,             /*     Input (Data,Var,Abs) -> byte 5 */
    0x09, 0x54,             /*     Usage (Contact Count) */
    0x15, 0x00,             /*     Logical Minimum (0) */
    0x25, 0x01,             /*     Logical Maximum (1) */
    0x75, 0x08,             /*     Report Size (8) */
    0x95, 0x01,             /*     Report Count (1) */
    0x81, 0x02,             /*     Input (Data,Var,Abs) -> byte 6 */
    0xC0,                   /*   End Collection (Logical) */
    0x09, 0x55,             /*   Usage (Contact Count Maximum) */
    0x15, 0x00,             /*   Logical Minimum (0) */
    0x25, 0x01,             /*   Logical Maximum (1) */
    0x75, 0x08,             /*   Report Size (8) */
    0x95, 0x01,             /*   Report Count (1) */
    0xB1, 0x02,             /*   Feature (Data,Var,Abs) -> maxcontacts = 1 */
    0xC0,                   /* End Collection (Application) */

    /* ---- Keyboard, Report ID 2 ---- */
    0x05, 0x01,             /* Usage Page (Generic Desktop) */
    0x09, 0x06,             /* Usage (Keyboard) */
    0xA1, 0x01,             /* Collection (Application) */
    0x85, 0x02,             /*   Report ID (2) */
    0x05, 0x07,             /*   Usage Page (Key Codes) */
    0x19, 0xE0,             /*   Usage Minimum (0xE0) */
    0x29, 0xE7,             /*   Usage Maximum (0xE7) */
    0x15, 0x00,             /*   Logical Minimum (0) */
    0x25, 0x01,             /*   Logical Maximum (1) */
    0x75, 0x01,             /*   Report Size (1) */
    0x95, 0x08,             /*   Report Count (8) */
    0x81, 0x02,             /*   Input (Data,Var,Abs) -> modifiers */
    0x95, 0x01,             /*   Report Count (1) */
    0x75, 0x08,             /*   Report Size (8) */
    0x81, 0x03,             /*   Input (Const) -> reserved byte */
    0x05, 0x07,             /*   Usage Page (Key Codes) */
    0x19, 0x00,             /*   Usage Minimum (0) */
    0x29, 0x65,             /*   Usage Maximum (0x65) */
    0x15, 0x00,             /*   Logical Minimum (0) */
    0x25, 0x65,             /*   Logical Maximum (0x65) */
    0x75, 0x08,             /*   Report Size (8) */
    0x95, 0x06,             /*   Report Count (6) */
    0x81, 0x00,             /*   Input (Data,Ary,Abs) -> 6 keys */
    0xC0,                   /* End Collection */
};

#endif /* IZUKI_REPORT_MAP_H_ */
