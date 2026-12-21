# 把一台手机改成【我们的】短信网关节点

适用：跑卡多宝 + 16 槽卡库、**不装 GCash、不需要过 Play Integrity** 的纯短信网关手机
(如当前这台 Pixel 5 / redfin，装了 PixelExperience，被 maochi 用 boot_setup.sh 控着)。

目标：**去掉 maochi 的开机启动，换成我们的**（连我们的后端、挡掉 maochi），并让 agent 开机自启。

## 为什么必须先解锁

该 ROM `verity=enforcing` + `bootloader=locked`，`/system` 只读且受 dm-verity 校验，
**运行中改不了**。要改 `boot_setup.sh` 必须先解锁 bootloader、再关 verity。
`sys.oem_unlock_allowed=1`（允许解锁），`/data` 无重要数据（清空无损失），
卡多宝的槽→号码映射存在卡库适配器硬件上（不随 /data 清空丢失）。

## 步骤（一台，约 15 分钟）

> ⚠️ 解锁会**清空 /data**。以下 fastboot 步骤在电脑上跑；解锁确认要**在手机上按音量/电源键**，遥控做不了。

### 1. 打开 OEM 解锁开关
设置 → 关于手机 → 连点版本号进开发者模式 → 开发者选项 → 打开 **OEM 解锁** 和 **USB 调试**。

### 2. 解锁 bootloader（清空 /data）
```bash
adb reboot bootloader
fastboot flashing unlock        # 手机屏幕出现确认 → 用音量键选 Yes、电源键确认
# 解锁后自动 wipe + 重启；重新进系统、连回 adb
```

### 3. 关闭 verity（机内 avbctl，免刷 vbmeta）
```bash
adb root
adb shell avbctl disable-verification
adb shell avbctl disable-verity 2>/dev/null   # 有就一起关
adb reboot
```

### 4. 换掉 boot_setup.sh
```bash
adb root && adb remount            # verity 关了才 remount 得动 /system
adb push mobile-agent/provisioning/boot_setup.sh /system/bin/boot_setup.sh
adb shell chmod 755 /system/bin/boot_setup.sh
adb shell chown root:shell /system/bin/boot_setup.sh
# boot_setup.rc 沿用原来的(它只负责在 boot_completed 时跑 boot_setup.sh)，不用改
```

### 5. 装我们的 agent + 配置
```bash
# 把 mobile-agent/autojs 打包成 apk(见 ../README.md「打包成独立 APK」)，包名设 com.gpo.payoutagent
adb install -r PayGPOAgent.apk
# 在 agent 的 config 里填 GATEWAY_BASE_URL 指向我们的后端、GCASH_NUMBER 等
```
（可选）把 agent 烧进 `/system/app/` 让它成系统应用、免装且抗 /data 清空：
```bash
adb push PayGPOAgent.apk /system/app/PayGPOAgent/PayGPOAgent.apk
adb shell chmod 644 /system/app/PayGPOAgent/PayGPOAgent.apk
```

### 6. 重启验证
```bash
adb reboot
# 起来后看日志：应显示换端口、Shizuku、agent 已拉起，且 maochi 连 5555 失败
adb shell cat /data/local/tmp/boot_setup.log
adb connect <手机IP>:5566        # 我们的端口
```

## 我们的 boot_setup.sh 改了什么（vs maochi）

| maochi | 我们 |
|---|---|
| adb tcp **5555**（maochi 连这个） | adb tcp **5566**（挡掉 maochi，改我们的端口） |
| 起 Shizuku（供 maochi 远程） | 起 Shizuku（供**我们的** agent） |
| 无 agent（maochi 远程 adb 驱动） | **拉起我们的 agent**（连我们后端、收发短信、切卡） |
| 跳向导/常亮/开数据 | 一样保留 |

## 批量刷其他手机（后续 #3 打包 ROM）

这一台改好、验证通过后，把它做成母镜像即可批量刷同型号(redfin)：
提取改好的 system/product → 用我们的 AVB key 重签 → fastboot 批量刷 →（可选重锁）。
详见后续 ROM 打包说明（待做）。
