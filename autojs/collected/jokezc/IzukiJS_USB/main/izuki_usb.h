/*
 * USB transport: CDC ACM (control channel, framed) + HID (touch + keyboard).
 */
#ifndef IZUKI_USB_H_
#define IZUKI_USB_H_

#include "esp_err.h"

/* Install TinyUSB with the composite descriptor and start the CDC receive
 * task. izuki_input_init() must have run first. */
esp_err_t izuki_usb_start(void);

#endif /* IZUKI_USB_H_ */
