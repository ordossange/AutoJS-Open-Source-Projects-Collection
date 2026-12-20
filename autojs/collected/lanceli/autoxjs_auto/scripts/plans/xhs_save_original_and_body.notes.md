# 小红书图文详情自动化经验（专项）

## 适用范围

- 仅适用于小红书图文笔记详情页的“保存原图 + 提取正文”场景。

## 页面与控件经验

- 图文页识别可用 `descContains("图片,第")`（例如“第1张,共N张”）。
- “保存”文本节点通常 `clickable=false`，应命中后向上回溯可点击祖先（常见 `hop=2`）。
- 顶部作者昵称节点常见 `resource-id="com.xingin.xhs:id/nickNameTV"`，正文提取时应排除。

## 文件落盘与映射经验

- 在本机型实测中，保存图片落盘常见路径为 `/storage/emulated/0/DCIM/Camera_XHS_*.jpg`（对应 `/sdcard/DCIM`）。
- AutoX 的 `files.listDir` 在部分 ROM 下可能看不到刚写入文件，即使 `adb shell` 能看到。
- 该场景建议使用 `MediaStore.Images.Media` 查询增量，按 `contentUri/path` 做差分并映射 `index -> file`。
- `MediaStore` 可能出现重复记录，需按 `path` 或 `contentUri` 去重。

## 文本提取经验

- 不要用“第一个可见文本”直接当标题，容易误取作者昵称。
- 建议按结构提取：
  - 先排除作者节点（如 `nickNameTV`）
  - 在内容区（下半屏）中取最长文本作为正文
  - 取正文上方最近短文本作为标题

## 调试与稳定性

- 推荐日志：`index`、命中选择器、祖先回溯层级、before/after 计数、新增文件路径。
- 避免固定长 `sleep`，改用短轮询（例如 500~800ms）+ 最大次数。
- `adb shell am start -W` 可能阻塞，建议常规运行不加 `-W`，配合 `adb logcat -s GlobalConsole:D` 观察执行。
