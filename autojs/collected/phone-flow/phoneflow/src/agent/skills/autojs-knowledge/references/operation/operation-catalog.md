# AutoJS 操作分类库（operation-catalog）

> 全量 AutoJS 标准版基础操作分类，供生成算法参考选择。**生成 action 时据此选操作模板**。
> 注意：标准版（非Pro）无 `shell()`（需 root，报 'su' not found）、无部分 Pro API。
> **用法（2026-08-17 定稿）**：同一操作场景参考本分类库产出**候选操作序列（带优先级）**，生成算法可重试逐个尝试——不是只选一个模板写死。

## A. 点击类
| API | 说明 | 适用 |
|-----|------|------|
| `click(x, y)` | 坐标点击 | **通用首选**（自绘控件有效）|
| `click(bounds.centerX(), bounds.centerY())` | 控件中心坐标点击 | **推荐**（自绘控件有效）|
| `element.click()` | 无障碍点击(performAction) | **禁用**（高德自绘不响应）|
| `longClick(x, y)` / `longClick()` | 长按 | 长按操作 |
| 找可点击祖先 | `while(p && !p.clickable()) p=p.parent()` | 文本不可点，父容器可点 |

## B. 滑动/滚动类
| API | 说明 |
|-----|------|
| `swipe(x1,y1,x2,y2,ms)` | 滑动 |
| `scrollDown()/scrollUp()/scrollLeft()/scrollRight()` | 滚动 |
| `scrollForward()/scrollBackward()` | 前后滚动 |
| `fling(x1,y1,x2,y2,duration)` | 快速滑动 |
| `gesture(duration, [x1,y1,x2,y2,...])` | 手势 |

## C. 导航/按键类
| API | 说明 |
|-----|------|
| `back()` | 返回（可能退过头，注意页面层级）|
| `home()` | 回桌面 |
| `press(keyCode)` | 按键（66=回车 4=返回 3=Home）|
| `recents()` | 最近任务 |
| `notifications()` | 通知栏 |
| `app.launch(package)` | 启动 app |
| `app.openAppSetting(package)` | 打开 app 设置 |
| `app.closePackage(package)` | 关闭 app（需权限）|

## D. 输入类
| API | 说明 |
|-----|------|
| `setText("文本")` | 写值（**不触发响应**，配回车）|
| `点搜索/确认按钮` | 回车触发搜索（**setText+回车有效**）|
| `input("文本")` | 模拟键盘（**高德无效**）|
| `keyCode(66)` | 按键码 |
| `ed.setText("")` | 清空 |
| 坐标点击聚焦 | `click(bounds中心)`（ed.click() 不聚焦）|

## E. 查找/定位类
| API | 说明 |
|-----|------|
| `id("id")` | id 定位（**优先**）|
| `className("class")` | 类定位 |
| `text("文本")` / `textContains()` / `textMatches()` | 文本定位 |
| `desc("描述")` | 描述定位 |
| `.findOne(timeout)` / `.find()` | 查找 |
| `.parent()` / `.children()` / `.bounds()` | 层级导航 |
| `.bounds().top/left/centerX()/centerY()` | 位置取用 |

## F. 等待/同步类
| API | 说明 |
|-----|------|
| `sleep(ms)` | 等待 |
| `.findOne(timeout)` | 带超时等待 |
| `id("xx").waitFor()` | 条件等待 |

## G. 状态/判断类
| API | 说明 |
|-----|------|
| `.exists()` | 存在判断 |
| `.isFocused()` | 是否聚焦 |
| `.clickable()` / `.enabled()` / `.editable()` | 控件状态 |
| `.text()` / `.bounds()` / `.className()` | 取属性 |
| `currentPackage()` | 当前包名（标准版不可靠，慎用）|

## H. 结果/协议类
| API | 说明 |
|-----|------|
| `$p.__result__` | 结果协议（status/summary/error/data）|
| `console.log()` | 日志 |
| `toast()` | 提示 |
