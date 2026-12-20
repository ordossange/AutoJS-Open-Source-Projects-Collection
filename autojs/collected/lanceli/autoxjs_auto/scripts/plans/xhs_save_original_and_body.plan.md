# 小红书笔记详情页：保存原图（多张）+ 导出正文计划

## Topic

- `xhs_save_original_and_body`
- 探索目录：
  - `dumps/xhs_save_original_and_body/`
  - `scripts/tmp/xhs_save_original_and_body/`
  - `exports/xhs_save_original_and_body/`

## 入口与页面识别

- 入口：手动进入小红书笔记详情页。
- 页面识别依据（来自 dump）：
  - 图片区域：`content-desc` 命中 `图片,第1张,共4张`
  - 顶部更多按钮：`resource-id="com.xingin.xhs:id/moreOperateIV"`（可点击）
  - 正文可见文本：`TextView`（标题 + 正文）

## 已完成探索记录

1. 抓取当前详情页快照  
   - 文件：`window_dump_step01_detail_current.xml`
2. 临时脚本验证“导出正文”  
   - 脚本：`tmp_step01_extract_body.js`
   - 结果：成功导出
   - 导出物：
     - `exports/xhs_save_original_and_body/body_step01.json`
     - `exports/xhs_save_original_and_body/body_step01.txt`
3. 临时脚本验证“长按图片 -> 点击保存”  
   - 脚本：`tmp_step02_save_current_image.js`
   - 结果：成功点击保存，日志显示命中文本后上溯 `clickable` 祖先（`hop=2`）
4. 临时脚本验证“多张循环保存”  
   - 脚本：`tmp_step03_save_all_images.js`
   - 结果：识别总数 `4`，逐张保存 `index=1..4` 均成功
5. 保存后再次抓取快照  
   - 文件：`window_dump_step03_after_save_all.xml`

## 定位策略（本页）

- 图片容器（首选）：`descContains("图片,第")`
- 保存菜单项（首选）：`text("保存")` 或 `textContains("保存")`
- 点击规则（强制）：命中 `TextView` 后，不直接点击文本节点，先逐级向上寻找 `clickable=true` 祖先再点击。
- 正文提取（首选）：遍历 `className("android.widget.TextView")`，过滤“点赞/收藏/评论/说点什么...”等操作文本。

## 等待与重试建议

- 每个关键动作前后建议 `sleep(800~1200ms)`。
- `findOne` 超时建议：
  - 图片区域：`3000~5000ms`
  - 保存菜单：`2500~3500ms`
- 菜单未出现时：
  - 重试长按 1 次（可延长到 `1000~1200ms`）
  - 仍失败则重新 dump 并确认页面未切到视频/评论层

## 完成态断言点

- 原图保存动作：日志出现 `save index=N, ok=true`，并且脚本完整执行到 `done`。
- 正文导出动作：导出文件存在且非空（`body_step01.json` / `body_step01.txt`）。

## 失败兜底

- 出现“无障碍已启用但未运行”：
  - 在 AutoX.js 里重新开关无障碍服务后重跑脚本。
- 未找到“保存”：
  - 先确认是图文笔记（`descContains("图片,第")`），再检查长按位置是否落在图片区域中心。
- 多图流程中断：
  - 从当前页重新运行 `tmp_step03_save_all_images.js`，或手动滑到目标图后运行 `tmp_step02_save_current_image.js`。

## 临时脚本清单

- `scripts/tmp/xhs_save_original_and_body/tmp_step01_extract_body.js`
- `scripts/tmp/xhs_save_original_and_body/tmp_step02_save_current_image.js`
- `scripts/tmp/xhs_save_original_and_body/tmp_step03_save_all_images.js`
