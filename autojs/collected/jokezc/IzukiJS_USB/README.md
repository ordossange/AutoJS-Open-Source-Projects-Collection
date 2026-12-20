# IzukiJS_USB

**非官方配套固件**，由作者独立开发，配合 [Izuki JS](https://github.com/BUGJI/IzukiJS) 使用。

- 它不是 Izuki JS 官方项目的一部分。
- 名字里的 IzukiJS 只用来说明它和 Izuki JS 配套。

ESP32-S3 用一根 USB 线接到手机上，就成了一块“USB 版 HID 板”：手机把它认成真实的触摸屏和键盘，Izuki JS 通过同一根线上的串口给它下命令。

- 能力和蓝牙 HID 板（[IzukiJS_HID](https://github.com/BUGJI/IzukiJS_HID)）相同：
  - 点击、长按、滑动；
  - 带停顿的曲线手势；
  - 按键和英文文字输入。
- 控制协议也沿用蓝牙板的 v3。
- 和蓝牙比，不需要配对，也不受蓝牙连接质量影响。

## 硬件

- ESP32-S3，16MB Flash。
- 用原生 USB 口（GPIO19/20）接手机，需要 OTG 转接头或 Type-C 公对公数据线。
- 日志从 UART0（115200）输出。

## USB 设备

| 项 | 值 |
|---|---|
| VID:PID | `303a:4004` |
| 产品名 | `Izuki USB HID`（App 按它认板子） |
| 序列号 | 芯片 MAC |
| 接口 0/1 | CDC ACM，控制通道，接口名 `Izuki Control fw=<版本>` |
| 接口 2 | HID，报告描述符与蓝牙板相同：report id 1 单点触摸屏（0..32767），report id 2 键盘 |
| bcdDevice | 固件版本，`major<<8 \| minor<<4 \| patch` |

## 控制协议

- 命令和事件的内容与蓝牙板完全相同（`main/izuki_proto.h`）：`CMD_HANDSHAKE`、`CMD_TAP`、`CMD_GESTURE`、`EVT_STATUS` 等。
- USB 串口是字节流，没有消息边界，所以每一帧外面再包一层：

```
0xA5 | 长度 u16 小端（1..260） | 负载 | CRC-8
```

- CRC-8 的参数：多项式 0x07，初值 0，不反转（CRC-8/SMBUS）。计算范围是两个长度字节加上负载。
- 遇到长度越界、CRC 错误，或者一帧收到一半后停了 100 ms，这一帧就整帧丢弃，然后从下一个 `0xA5` 重新开始。
- App 打开串口时要拉高 DTR。
- 状态标志的含义：
  - `LINK_UP`：USB 已被手机配置好；
  - `ENCRYPTED`：与 `LINK_UP` 相同，因为有线连接不需要配对；
  - `HID_READY`：与 `LINK_UP` 相同；
  - `APP_READY`：DTR 已拉高。

## 安全行为

- **会话结束时抬起**：DTR 断开、总线复位、拔线或 USB 挂起时，取消正在执行的动作，先抬起触点、松开按键，再执行新命令。
- **按住超时**：触点或按键被留在按下状态、3 秒内没有新帧时，自动抬起。
- **握手即新会话**：每次握手都取消旧会话里排队和正在执行的动作。

## 编译

- 环境：ESP-IDF v5.4.1。
- 依赖：`espressif/esp_tinyusb`，版本固定在 `dependencies.lock`。第一次编译需要联网下载。

```
idf.py set-target esp32s3
idf.py build
```

在 autojs 工作区里，用 `scripts/linux/build-usb-hid.sh` 编译、合并镜像并检查。

## 刷写

1. 按住 BOOT 键插上电脑，进入下载模式。
2. 用 esptool 把合并镜像写到 0x0：

```
python -m esptool --chip esp32s3 --port COMx --baud 460800 write-flash 0x0 Izuki_js_usb.merged.bin
```

## 许可证

- 作者自写的代码：MIT 许可证，见 `LICENSE`（Copyright (c) 2026 jokezc）。
- `main/izuki_input.c`、`main/izuki_input.h`、`main/izuki_proto.h`、`main/izuki_report_map.h`：改编自 [BUGJI/IzukiJS_HID](https://github.com/BUGJI/IzukiJS_HID)，按 MIT 许可证保留原版权声明，见 `LICENSES/IzukiJS_HID-MIT.txt`。
