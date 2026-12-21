# 红米刷机 + 装 agent 指南（红米 9A / 6A）

目标：把便宜的旧红米刷成**干净无 GApps 的 AOSP ROM**（省内存、不杀后台），装上我们的 agent，
接卡多宝外接卡池，做短信收发 + 充值闭环 +（Android 11+ 时）远程控制。第一台配好后打包**母镜像**批量刷。

---

## 0. 为什么刷干净 ROM

- 2GB 内存的红米跑原厂 MIUI 很挤，且 MIUI **疯狂杀后台**，7×24 短信中继不稳。
- 干净 **no-GApps** ROM 去掉 Google 服务，省几百 MB，后台常驻稳，是这类机器的正解。

## 1. 选 ROM（已验证有可用版本）

| 机型 | codename | 芯片 | 推荐 ROM | Android | 远程控制 |
|------|----------|------|----------|---------|----------|
| 红米 9A | `dandelion` | 联发科 Helio G25 (MT6762) | **LineageOS 20** | 13 | ✅ |
| 红米 6A | `cactus` | 联发科 Helio A22 | **LineageOS 18 / NusantaraProject** | 11 | ✅（需 A11+）|

> 远程看屏用无障碍 `takeScreenshot()`，**需 Android 11(API 30)+**。两台都能刷到 11+，故都支持。
> ⚠️ 联发科自定义 ROM 参差 —— 刷前确认该构建 **SIM / 短信 / STK 正常**，别拿半成品。装完先验证再批量。

- 红米 9A LineageOS 20 指南（含秒解锁 + TWRP）：
  https://xdaforums.com/t/guide-rom-lineageos-20-0-13-install-lineageos-on-redmi-9a-dandelion-with-instant-unlock-twrp.4675879/
- 红米 9A 另一份指南：https://xdaforums.com/t/guide-install-lineageos-on-redmi-9a.4754461/
- 红米 6A Android 11（LineageOS 18）：https://theupgradeguide.com/install-android-11-on-redmi-6a-lineageos-18-how-to-guide/
- 红米 6A NusantaraProject A11：https://encikkunci.wordpress.com/2021/01/31/nusantaraproject-2-5-1-android-11-custom-rom-for-redmi-6a-cactus/

## 2. 解锁 Bootloader（联发科有捷径）

两台都是联发科，芯片吃 **BROM 漏洞**，可用 **mtkclient** 直接解锁 + 刷机，**绕开小米官方等待期/账号名额**：

```bash
# mtkclient: https://github.com/bkerler/mtkclient
python -m pip install -r requirements.txt
# 手机关机，按住音量键接 USB 进 BROM；解锁：
python mtk da seccfg unlock
```

> 官方 Mi Unlock 也行，但要绑账号等几天，不推荐。

## 3. 刷 ROM

按所选 ROM 指南走，通用流程：
1. 解锁后刷 **TWRP**（`fastboot flash recovery twrp.img`）或直接用 mtkclient 刷分区。
2. 进 TWRP → wipe（data/cache）→ 刷 ROM zip → 不装 GApps（保持 vanilla）。
3. 重启进系统，跳过/最简化初始向导（无 Google 账号）。
4. 开**开发者选项 → USB 调试**。

## 4. 装 agent + 配置（一键脚本）

连上 USB，跑：
```bash
cd mobile-agent/provisioning
./provision-redmi.sh                                  # 用内置默认后端地址
# 或指定后端 / 顺带装卡多宝：
GATEWAY_URL=https://api.elitepay8.com/api \
KADUOBAO_APK=/path/卡多宝.apk \
  ./provision-redmi.sh
```
脚本会：装 agent（授权）、装卡多宝（可选）、补授短信/电话权限、开无障碍、设默认短信、
加电池白名单、写后端地址、拉起 agent。**device_code 自动用 ANDROID_ID**，无需手配。

## 5. 卡多宝 APK（关键依赖，需实机提取）

干净 ROM 没有卡多宝，切卡靠它。**从现有 maochi 的 Pixel 上提取**（Pixel 连回电脑时执行）：
```bash
adb shell pm list packages | grep -i kadu     # 或投屏看包名
P=$(adb shell pm path <卡多宝包名> | sed 's/package://' | tr -d '\r')
adb pull "$P" ./卡多宝.apk
```
提取后放进本目录，`KADUOBAO_APK=./卡多宝.apk` 传给脚本。

## 6. 验证（批量前必做）

1. 后端设备列表 ~10s 出现本机（`AID...` 开头）。
2. 发条短信到卡上 → 短信记录出现 + 卡列表出现该卡。
3. 充值请求短信 → 自动回复 CASHOUT → GPO 记账（需先绑 GPO 账号）。
4. 插卡多宝 → 测切卡（STK 多号切换）。
5. 后端点"远程"→ 能看屏 + 点控（A11+）。
6. 放一整天，确认后台不被杀（干净 ROM 应稳）。

## 7. 量产：打母镜像

第一台（9A 或 6A）验证 OK 后，用 mtkclient `readback` 或 `r` 把已配好的分区
（system/vendor/data 视方案）dump 成母镜像，之后同型号新机 mtkclient 直接刷，秒复制。
（不同 codename 各做一个母镜像；device_code 用 ANDROID_ID 会各机不同，无需清。）

---

### 已知注意
- 2GB 内存：干净 ROM 够用，但别再多装无关 app。
- 联发科 ROM 稳定性因构建而异 —— 认准能用的版本号再批量。
- 卡多宝软线接头要能插进红米卡托（机械适配，需实测）。
