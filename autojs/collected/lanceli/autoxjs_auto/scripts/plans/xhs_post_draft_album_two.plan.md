# 小红书发笔记（相册前两张 + 填写标题正文 + 存草稿）实施计划

## Topic

- `xhs_post_draft_album_two`
- 快照目录：`dumps/xhs_post_draft_album_two/`
- 临时脚本目录：`scripts/tmp/xhs_post_draft_album_two/`

## 已验证流程（探索结论）

1. 首页点击底部 `发布`（`content-desc="发布"`，可点击）。
2. 发布弹层点击 `从相册选择`（文本可点击）。
3. 进入相册页（`CapaAlbumActivity`）后，选择前两张：
   - 不是点图片主体，而是点每张右上勾选区域（首行两张坐标实测可用：`(285,388)`、`(647,388)`）。
   - 选中后出现角标 `1`、`2`，底部变为 `下一步(2)`。
4. 点 `下一步(2)` 进入图片编辑页（`ImageEditActivity3`）。
5. 再点编辑页底部 `下一步` 进入发文编辑页（`CapaPostNotePlatformActivity`）。
6. 发文页填写：
   - 标题输入框：默认 `添加标题`
   - 正文输入框：默认 `添加正文或发语音`
7. 点击 `存草稿`（顶部或底部均可点击）。
8. 点击底部 `存草稿` 后会弹确认框：
   - 文案：`确认保存笔记至草稿箱吗?`
   - 按钮：`取消` / `确定`
9. 点击 `确定` 后离开发文页，回到小红书首页流（`IndexActivityV2`）。

## 定位策略（建议）

- `发布`：`desc("发布").clickable(true)`
- `从相册选择`：`text("从相册选择").clickable(true)`
- 相册页选图：
  - 主策略：优先命中每张图右上勾选区域节点（可点击容器）；
  - 兜底：固定坐标点击首行前两张勾选位（仅当前分辨率临时可用）。
- 相册下一步：`textMatches(/下一步\\(\\d+\\)|下一步/)`
- 编辑页下一步：`text("下一步").clickable(true)`
- 发文页标题：`className("android.widget.EditText").text("添加标题")`（或首个 EditText）
- 发文页正文：`className("android.widget.EditText").text("添加正文或发语音")`（或第二个 EditText）
- 存草稿：优先 `text("存草稿").clickable(true)`（顶部按钮与底部按钮二选一命中即可）
- 确认弹窗：
  - 标题文本：`text("确认保存笔记至草稿箱吗?")`
  - 确认按钮：`text("确定").clickable(true)`
  - 取消按钮：`text("取消").clickable(true)`

## 等待与重试建议

- 页面跳转统一采用“短轮询 + 上限重试”：
  - 每次动作后 `sleep(800~1200ms)`；
  - 关键节点 `findOne(3000~5000)`，失败最多重试 2~3 次。
- 每次页面变化后必须 `uiautomator dump` 刷新结构，不使用旧 XML。

## 完成态断言

- 选图完成态：
  - 相册页存在角标 `1`、`2`；
  - 按钮文本为 `下一步(2)`。
- 发文编辑完成态：
  - 标题/正文输入框存在已填文本；
  - 点击 `存草稿` 后出现确认弹窗；
  - 点击 `确定` 后离开发文页（本轮实测回到首页流）。

## 失败兜底

- 若误入单图预览（`MaterialPreviewActivity`），先 `back()` 回相册网格再选图。
- 若点图片主体导致预览，改点右上勾选区域（不要点主体）。
- 若 `存草稿` 点击无效：
  - 先点输入法 `完成` 收键盘；
  - 再点顶部 `存草稿` 按钮重试。
- 若点击后无弹窗，优先改点底部 `存草稿`（更稳定触发确认框）。
- 弹窗出现后必须显式点击 `确定`，不能依赖自动消失。
- 若仍失败，执行一次 `back()`，优先在退出弹层中选择 `存草稿`。

## 本轮关键产物

- `dumps/xhs_post_draft_album_two/step07_after_select_two_checkbox.pretty.xml`（已选中 1/2）
- `dumps/xhs_post_draft_album_two/step09_enter_publish_editor.pretty.xml`（标题/正文/存草稿控件）
- `dumps/xhs_post_draft_album_two/step12_after_back_prompt.pretty.xml`（离开发文后状态）
- `dumps/xhs_post_draft_album_two/step16_after_bottom_save_tap.xml`（存草稿确认弹窗）
- `dumps/xhs_post_draft_album_two/step17_after_confirm_dialog_save.pretty.xml`（确认后回首页流）
