/*
 * 门店助手 · 硬件授权器（Store Key）  v1.0.0
 * ============================================================
 * 目标板：ESP32-S3（**必须是 S3**，C3 没有 USB OTG，做不了 HID）
 * 推荐板：ESP32-S3-N16R8 双 Type-C（¥22 那款）
 * 框架：Arduino-ESP32 core 2.0.14 或 3.x
 *
 * 这块板子只做一件事：
 *   插到手机上时，被识别成一个 USB HID 键盘，VID/PID/序列号是我们自定义的。
 *   门店助手 App 靠 VID/PID 判断「授权器在不在」。
 *   板子本身不发任何按键（所以不会干扰老板操作），只做身份标识。
 *
 * 烧录时改 KEY_SERIAL：第一块 STORE-01，第二块 STORE-02
 * ============================================================
 */

#include "USB.h"
#include "USBHIDKeyboard.h"

USBHIDKeyboard Keyboard;

// ⚠⚠ 这四个值必须和 store-guard.js 的 CFG.usbVid / CFG.usbPid 完全一致
//     改这里就必须改那里，否则手机上认不出来
#define KEY_VID     0x303A        // Espressif 官方 VID
#define KEY_PID     0x8A01        // 门店助手专用 PID
#define KEY_NAME    "StoreKey"
#define KEY_MANUF   "StoreAssistant"
#define KEY_SERIAL  "STORE-01"    // ← 第二块板子改成 "STORE-02" 再烧一次

void setup() {
  // 串口日志走 UART（板子上那个 CH343 的 Type-C 口能看），波特率 115200
  Serial.begin(115200);
  delay(300);

  Serial.println();
  Serial.println("========================================");
  Serial.println("  门店助手 · 硬件授权器");
  Serial.println("========================================");
  Serial.printf("  VID     : 0x%04X\n", KEY_VID);
  Serial.printf("  PID     : 0x%04X\n", KEY_PID);
  Serial.printf("  Name    : %s\n", KEY_NAME);
  Serial.printf("  Serial  : %s\n", KEY_SERIAL);
  Serial.println("----------------------------------------");
  Serial.println("  运行口：插「ESP32-S3 直通 Type-C USB&OTG」");
  Serial.println("  烧录口：插另一个（CH343）");
  Serial.println("========================================");

  // 身份标识：必须在 begin() 之前设置
  USB.VID(KEY_VID);
  USB.PID(KEY_PID);
  USB.productName(KEY_NAME);
  USB.manufacturerName(KEY_MANUF);
  USB.serialNumber(KEY_SERIAL);

  // 注册成 HID 键盘（只注册，不发键）
  Keyboard.begin();

  // 启动 USB 栈
  USB.begin();

  Serial.println("USB 已启动，插到手机上试试");
}

void loop() {
  // 什么都不做。
  //
  // 为什么不做：
  //   1. 板子的作用是"身份凭证"，不是"遥控器"——越简单越不会出故障
  //   2. 一发按键就可能干扰老板正在做的事（比如误触返回键退出微信）
  //   3. 不发按键 = 没有中断传输 = 手机几乎不耗电
  //
  // 以后想加「板载 BOOT 键当急停」，在这里读 GPIO0，
  // 按下时 Keyboard.write(KEY_ESC) 即可（ESC 在安卓上等于返回键）。
  delay(1000);
}
