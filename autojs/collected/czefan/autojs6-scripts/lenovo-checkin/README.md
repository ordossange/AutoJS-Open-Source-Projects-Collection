# 联想 App 自动签到

在 AutoJs6 的 Rhino 普通脚本模式下运行，包名为 `com.lenovo.club.app`。保留原脚本已验证的签到控件 ID 和“展开详情”结果校验。建议使用较新的 AutoJs6；Shizuku 基础接口从 6.4.0 开始提供，新接口均做能力检测。

## 使用

1. 把 `lenovo-checkin.js` 放到设备上可读写的脚本目录，用 AutoJs6 打开。
2. 复制同目录的 `.env.example` 为 `.env`，填写 PIN、PushPlus Token，并核对设备参数和键盘坐标。
3. 手动登录联想 App，启用 AutoJs6 无障碍服务。需要 Shizuku 时先启动服务，并在 AutoJs6 中开启相应授权。
4. 首次在已解锁、竖屏状态运行，确认能进入签到页并识别“展开详情”，再验证锁屏运行。
5. 在 AutoJs6 中为该本地脚本创建每日定时任务。

不要添加 `"ui"` 或 `"nodejs"` 模式声明。设备端不需要 Node.js 或 npm 依赖。

## 环境配置：.env

设备相关参数与凭据统一放在 `.env`，换设备时不用修改签到逻辑。

| 变量 | 默认行为 / 模板值 |
| --- | --- |
| `PUSH_TOKEN` | 留空或填 xxx 时不推送；仅异常报警 |
| `UNLOCK_PASSWORD` | 6 位数字 PIN，保留开头的 0；已经解锁时可留空 |
| `ENABLE_UNLOCK` | true，锁定时允许解锁 |
| `ENABLE_LOCK` | true，本次操作过设备后尝试锁屏；调试时可关闭 |
| `ENABLE_SHIZUKU` | true，可用时辅助无障碍初始化、PIN 输入、熄屏与停止应用 |
| `ENABLE_CONSOLE_SHOW` | false，开启需悬浮窗权限，窗口可能遮住控件 |
| `ENABLE_ROOT_CLOSE` | false，仅在已配置 Root 的设备上按需开启 |
| `ENABLE_PUSH` | true，配置 Token 后发送异常通知 |
| `UNLOCK_METHOD` | auto；也可指定 shizuku 或 coords |
| `UNLOCK_KEYBOARD_WIDTH` / `UNLOCK_KEYBOARD_HEIGHT` | 模板为 1200 / 2000，源码不预设键盘尺寸 |
| `UNLOCK_KEY_0` ～ `UNLOCK_KEY_9` | 每项填写 x,y，模板沿用原平板的坐标 |

例如：

```dotenv
UNLOCK_METHOD=coords
UNLOCK_KEYBOARD_WIDTH=1200
UNLOCK_KEYBOARD_HEIGHT=2000
UNLOCK_KEY_1=410,1160
UNLOCK_KEY_0=600,1715
```

完整十键模板见 `.env.example`。布尔值只支持 true/false 或 1/0。

配置只读取一次，优先级为 **脚本目录 .env > 进程环境变量 > 默认值**；不会搜索其他工作目录的凭据。支持 BOM、CRLF、单/双引号、空格分隔的行尾注释和可选 export，不支持变量展开或引号内转义。显式空值优先。

`.env` 和运行锁文件已被 Git 忽略。`.env` 是本地明文文件，并非加密存储，不要提交真实凭据。

## 解锁行为

- 通过 Android KeyguardManager 查询锁屏状态，不根据前台包名猜测。
- 已经解锁时不输入 PIN。安全锁屏下 PIN 为空、占位值或格式不正确时停止并报告；无密码滑动锁只尝试滑动。
- auto 模式在输入前选择 Shizuku；不可用时选择坐标。一次运行最多输入一组 PIN。
- Shizuku 命令成功后仍检查锁屏是否解除；如果仍锁定，不会追加第二组 PIN。部分系统不接受 input text，这时核对密码后改用 coords。
- 坐标模式要求当前屏幕尺寸与环境配置一致，并检查按键坐标边界。相同分辨率不代表键盘布局一定相同，仍需校准。
- 换设备、显示缩放或键盘布局后重新校准，不自动按比例缩放坐标。

## 签到流程配置：CONFIG

以下保留在脚本中：应用包名、控件 ID、页面等待时间，以及：

| 配置 | 默认值 | 行为 |
| --- | --- | --- |
| `enableCloseApp` | false | 收尾时强行停止联想 App |
| `enableStartDelay` | false | 启动前随机延迟，期间不亮屏 |
| `maxStartDelay` | 180000 | 启动延迟的上限，毫秒 |

## 本版优化

- 使用系统文件锁阻止同目录脚本重复运行。重复任务不操作设备、不推送；不同目录的副本不共用此锁。
- 先初始化无障碍再操作屏幕。Shizuku 按官方服务组件追加，保留其他应用的无障碍服务；读取列表失败时不写入。
- 页面等待时同步检查广告，避免两个线程抢点击。限定联想包名、可见节点和精确文本；签到阶段不做通用广告拦截。
- 支持 App 恢复在首页、个人中心或签到页。选择器轮询替代固定的数秒等待。
- 保留可点击父节点与坐标兜底，限制父节点层数，并将落点约束在屏幕内的控件区域。
- “立即签到”只尝试一次。弹窗仅作辅助，最终以签到页“展开详情”确认结果；结果不明时报警。
- 收尾逐项执行：可选停止应用、返回桌面、隐藏控制台、释放亮屏、尝试锁屏，再发送异常通知。单项失败会记录并继续。
- 锁屏依次尝试无障碍动作、Shizuku KEYCODE_SLEEP 和系统按键，并核验实际熄屏。睡眠键是否立即安全锁定取决于设备锁定延迟与信任设置。
- 日志和推送隐藏配置中的 PIN、Token；内容做 HTML 转义，关闭 HTTP 自动重试。

随机延迟与落点偏移仅用于节奏调整，**不保证规避平台的自动化检测**。脚本不截图，不额外授予投屏和安全设置写入权限。

## 超时与退出

| 范围 | 默认值 |
| --- | --- |
| 普通控件等待 | 8 秒 |
| 无障碍就绪 / App 启动 | 各 15 秒 |
| 签到结果确认 | 12 秒 |
| 初始化、解锁与签到总预算 | 120 秒 |
| 收尾预算 | 15 秒 |
| 异常推送预算 | 15 秒 |

等待使用单调时钟，业务超时进入收尾。独立守护线程在业务和收尾总预算耗尽后强制停止当前脚本；守护线程不执行网络或 Shell。正常提前结束时，也会提前硬截止。

HTTP timeout 是连接、读取和写入各自的超时，并非整次调用总时限，最终总时限由守护线程约束。

如果 Android 原生调用一直阻塞，或用户/系统直接终止引擎，不能保证完成返回桌面、锁屏或送达推送。退出事件只尝试释放亮屏保持与文件锁，不做网络请求。锁文件存在不表示任务仍在运行，不要在运行中删除它。

## 常见问题

| 现象 | 处理 |
| --- | --- |
| 无障碍服务未就绪 | 在 AutoJs6 中手动启用；Shizuku 未授权时仍可手动启用无障碍 |
| PIN 输入后仍锁定 | 核对 PIN 和键盘是否显示；不接受文本注入的系统改用已校准坐标 |
| 未找到入口 / 签到结果不明确 | 检查登录状态和页面变化，用布局分析核对 ID |
| 未能确认应用停止 | 厂商设置页可能不同，优先用 Shizuku，或关闭 enableCloseApp |
| 收尾后屏幕仍亮 | 查看无障碍、Shizuku 状态和锁屏失败日志 |
| 无法建立运行锁 | 确认目录可写，并以本地文件方式运行 |

## 验证

电脑安装 Node.js 后，在仓库根目录执行：

```powershell
node --check lenovo-checkin/lenovo-checkin.js
node --test lenovo-checkin/tests/lenovo-checkin.test.cjs
```

测试模拟 Android / AutoJs6 接口，不连接设备、不执行真实签到、不发送通知。实际 UI、Rhino 与 Java 互操作、线程中断、OEM 锁屏及 Shizuku 权限仍需设备验证。

## 参考依据

- [AutoJs6 官方文档](https://docs.autojs6.com/#/)
- [Shizuku](https://docs.autojs6.com/#/shizuku)：服务列表合并、返回值；kill 从 6.6.1、state 从 6.7.0 提供。
- [Automator](https://docs.autojs6.com/#/automator)：无障碍状态、等待和锁屏。
- [Device](https://docs.autojs6.com/#/device)：方向、唤醒与亮屏保持。
- [Threads](https://docs.autojs6.com/#/threads)：原子整数、线程中断与生命周期。
- [HTTP 请求选项](https://docs.autojs6.com/#/httpRequestBuilderOptionsType)：分项超时、默认重试。
- [UiSelector](https://docs.autojs6.com/#/uiSelectorType)、[UiObject](https://docs.autojs6.com/#/uiObjectType)：包名、可见性与点击。
- [Engines](https://docs.autojs6.com/#/engines)、[Files](https://docs.autojs6.com/#/files)：脚本目录与工作目录。
- [Android KeyguardManager](https://developer.android.com/reference/android/app/KeyguardManager)：锁屏状态查询。
