# AutoJS 能力 API 全量（capability）

> 能力库深读文件。**主文件"一、能力概览"已够绝大多数生成**；此处为 8 类 API 详细参数/用法，罕见能力需细节时深读。

## 1. 查找/定位类（find 系列，核心）
| API | 说明 |
|-----|------|
| `id("xxx")` | 按 id 定位（**优先**，稳定唯一）|
| `className("xxx")` | 按类名定位 |
| `text("xxx")` / `textContains()` / `textMatches()` | 按文本定位 |
| `desc("xxx")` | 按描述定位 |
| `.findOne(timeout)` / `.findOnce()` / `.find()` | 查找单个/立即/全部 |
| `.parent()` / `.children()` | 层级导航（找可点击父容器）|
| `.bounds()` / `.bounds().centerX()/centerY()/top` | 取坐标/位置 |

## 2. 点击类
| API | 说明 |
|-----|------|
| `click(x, y)` | 坐标点击（**通用首选**，自绘控件有效）|
| `click(el.bounds().centerX(), centerY())` | 控件中心坐标点击（**推荐**）|
| `element.click()` | 无障碍点击（**备选**：原生控件可试，自绘/Canvas 不响应则换坐标点击）|
| `longClick(x, y)` | 长按 |
| 找可点击祖先 | `while(p && !p.clickable()) p=p.parent()` |

## 3. 输入类
| API | 说明 |
|-----|------|
| `setText("文本")` | 写值（**不触发响应**，配回车）|
| 点搜索/确认按钮 | 触发搜索（setText 后点按钮触发；press 不适配本设备，不用）|
| `input("文本")` | 模拟键盘（**高德无效**）|
| 坐标点击聚焦 | `click(bounds中心)`（ed.click() 不聚焦）|

## 4. 滑动/滚动类
| API | 说明 |
|-----|------|
| `swipe(x1,y1,x2,y2,ms)` | 滑动 |
| `scrollDown()/scrollUp()` | 滚动 |
| `fling(x1,y1,x2,y2,duration)` | 快速滑动 |
| `gesture(duration, [...])` | 手势 |

## 5. 导航/按键类
| API | 说明 |
|-----|------|
| `back()` | 返回（可能退过头，注意页面层级）|
| `home()` | 回桌面 |
| `press(keyCode)` | 按键（66=回车 4=返回 3=Home）|
| `app.launch(package)` | 启动 app |
| `app.openAppSetting(package)` | 打开 app 设置 |
| `app.closePackage(package)` | 关闭 app（需权限）|

## 5.5 应用信息查询类（package 识别用，2026-08-17 实测）
| API | 说明 |
|-----|------|
| `app.getPackageName(name)` | 应用名→包名（需完整 App 名，如"高德地图"）|
| `app.getAppName(pkg)` | 包名→应用名 |
| `context.getPackageManager().getInstalledApplications(0)` | **遍历全部已安装应用**（实测可用：243 应用，`loadLabel(pm).toString()` 取名做包含匹配找包名）——**`app.getInstalledApps()` 不存在**（AppUtils 无此函数，直接调用报错）；package 识别兜底用 PackageManager 而非 `shell()`（无 root 报 'su' not found）|

## 6. 感知类（autojs 原子能力，业务层封装成命令）
| API | 说明 |
|-----|------|
| `dumpUiHierarchy()` | 导出 UI XML（业务层封装成 probe-plane）|
| `requestScreenCapture()` | 请求截图权限 |
| `captureScreen(path)` | 截图保存 |
| `images.read()/save()` | 图片处理 |
| `uploadFile(path)` | 上传文件（截图上传网关文件服务）|

## 7. 等待/条件类
| API | 说明 |
|-----|------|
| `sleep(ms)` | 等待 |
| `.findOne(timeout)` | 阻塞等待元素出现（捕捉短暂窗口）|
| `.waitFor()` | 条件等待 |

## 8. 结果/状态类
| API | 说明 |
|-----|------|
| `$p.__result__` | 结果协议（status/summary/error/data）|
| `.exists()` / `.isFocused()` / `.clickable()` / `.enabled()` | 控件状态 |
| `console.log()` / `toast()` | 日志/提示 |
