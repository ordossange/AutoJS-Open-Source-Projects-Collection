# AutoJS 规范约束（guidelines）

> 生成/编写 AutoJS 脚本必须遵守的规范。**硬性规范**（违反会导致失败）与**经验规范**（踩坑总结）分类。

## 硬性规范（必须遵守）

1. **坐标点击优先**：操作一律用 `click(el.bounds().centerX(), el.bounds().centerY())`，**禁用 `element.click()`**
   - 原因：高德等**自绘/Canvas 控件**对 `element.click()`（无障碍 performAction）**不响应**，坐标点击（模拟真实触摸）有效
   - 曾致误判：`element.click()` 点击"看方案/开始导航"无效 → 误判"环境限制不可达"，实际坐标点击全可达
   - `input()` 对高德无效；`setText` 单独不触发；**setText+点搜索/确认按钮 触发搜索联想**
   - 聚焦：`ed.click()` 不聚焦（focused=false），**坐标点击才聚焦**

3. **结果必须返回 `$p.__result__`**：脚本末尾设置 status（success/failed/error），否则系统无法判断执行结果

4. **禁止 shell()**：标准版无 root 设备 `shell()` 报 'su' not found，不可用

## 经验规范（踩坑总结）

5. **探针用稳定 id**，禁可变文本/占位符（setText 后"输入终点"文本消失，探针失效）

5b. **打开类 fun（app_open）探针判断 app 前台，不判断特定页面**（2026-08-17 高德实测）：app 重启会**恢复上次离开的页面**而非首页（高德重启回到方案页），若打开 fun 探针用首页特征（如 weather_temperature_label）→ 误判 NO。`app.launch` 语义是"进入 app"不是"到首页"，探针应判 `currentPackage()` 在 app 内（或 OR 覆盖所有已知页特征），不依赖单一页面元素。

6. **定位顺序**：`id()` 优先 → `className()+enabled()` → `text()+父节点`
   - 注意：`text("输入终点")` 可能命中 **enabled=false 的占位节点**（同位置另有 enabled=true 可输入节点），需检查 enabled/clickable

7. **定位后检查控件状态**：enabled/clickable/focused，占位/禁用则向上找可交互父节点

8. **避免 bounds 硬编码**（脆弱），但可用 `bounds().top` 区分同 class 多个控件的相对位置（起点框 vs 终点框）

9. **聚焦判定**：submit 点击后 `probe-plane` 查 XML `focused=` 属性（不是看返回 ok），focused=true 才聚焦成功

10. **probe-plane 缓存陷阱**：连续感知可能返回旧 XML，脚本执行成功但感知"没变化"——对比 `data/probe/*.xml` 的 getmtime，新文件=页面真变；localPath 不变=缓存

11. **禁止穷举试错**：setText 填字后页面无响应，≤3 次排查仍失败 → 记 issue，不无限重试

12. **多候选操作禁止同时执行**：须单变量隔离测试（如 setText vs input 分别测，明确哪个生效）

13. **调试协作**：先生成脚本等确认，再执行（出脚本→确认→执行），不连写多步

## 环境限制

- 无 root：shell() 不可用
- 模拟环境：部分点击不触发自绘控件（但坐标点击可达）
- 启动竞态：app 强停后首启慢，探针加 findOne 等待

## ⚠️ "点击无效"排查顺序（2026-08-17 实证，勿轻易判环境限制）

操作后页面无变化时，**先按顺序排查，最后才判环境限制**（曾误判：高德导航"退出"10+ 种方式无效被判环境限制，实为两步操作+确认页倒计时）：

1. **探针/感知是否缓存**：对比 `data/probe/*.xml` 的 getmtime——localPath 不变=缓存，重新 probe-plane 拿最新（脚本执行成功但感知"没变化"常是缓存）
2. **是否需两步操作**：点击后可能进**确认页/中间页**（有确认/取消按钮），需立即点确认
3. **确认页是否有倒计时**：倒计时结束自动回原页，看起来"点击无效"——点退出后 sleep 短(≈500ms) 立即点确认
4. **是否点中可交互父容器**：文本节点可能 clickable=false 但**父容器 clickable=true**（如 desc="退出导航按钮" 的 ViewGroup），点父容器中心
5. **坐标点击 vs element.click**：确保用 `click(bounds.centerX(), bounds.centerY())`，不是 element.click()
6. **才考虑环境限制**：全部尝试后仍无效才记 issue（环境限制），并记录尝试清单

**验证技巧**：点击后立即 dump 页面（`dumpUiHierarchy` 或 textMatches 遍历）看是否出现中间态文本（如"退出导航/取消"），确认两步操作的存在。

## 探针生成/修改规范（探针修改铁律，从探索SKILL迁移）

> 任何探针（app/page/fun）的**生成/修改/重建**，遵循 `algo_gen_autojs`（选互斥因子：本页YES其他页NO；排除底部Tab栏/动态内容/全局通用文字黑名单）+ `algo_verify_probe`（全量互斥验证）。**禁止**自行 `set-probe` 覆盖现有探针（不经过因子选择+验证）。

### 探针生成强制约束（2026-08-28 综合治理强化，防 / 复发）

> **探针 = 结构化因子判定，零坐标零 bounds 依赖。** 探针唯一职责是"判当前是否该页/该弹窗"，不得含任何坐标、bounds、像素依赖（换分辨率/布局变化即失效）。

| 强制规则 | 说明 |
|---------|------|
| **R1 因子只用结构特征** | `text()/textContains()/textStartsWith()/id()/className()` + `selected()` 选中态 + `exists()`/`findOne()`。**禁 `bounds`/坐标作因子** |
| **R2 因子互斥（本页YES其他页NO）** | 因子必须是**该页独有**（内容区独有特征）；**公共文本禁作因子**（底部Tab名/顶部Tab名/导航文字/全局通用词——多页共存会 multi_hit） |
| **R3 排除 ViewPager 缓存残留** | ViewPager/Fragment 缓存页的节点**跨页仍在 DOM**，`text()` 可能命中缓存 → 因子必须用"选中态 + 反向排除"确认当前页（参考 probe-design-viewpager），或用 `selected()` 明确当前激活项 |
| **R4 content-desc 不作因子** | `desc()` 仅作定位辅助/点击，**不作探针因子**（content-desc 常命中隐藏/辅助节点， 根因） |
| **R5 生成后立即互斥快检** | 探针生成后、落库前：当前页 `probe-line` 检查 `hits==1`（本页唯一命中）；multi→重选因子≤2次；miss→重选 |
| **R6 禁 set-probe 覆盖** | 不经过因子选择+验证，禁止直接 `set-probe` 覆盖现有探针 |

- **探针因子选择**：优先稳定 id → className+内容文本 → 排除底部Tab/动态内容/全局通用文字；选中态 `selected()` 优先于裸文本（Tab/ViewPager 场景）
- **互斥性**：本页 YES、其他页 NO（探针互斥）
- **app 探针 OR 覆盖所有已知页特征**：app 探针要能识别 app 内所有页面，需 OR 组合各页稳定特征（2026-08-17 高德实测：仅首页特征导致路线页 probe-line 跳过页面探针）
- **⚠️ currentPackage 探针（2026-08-17 修正）**：`currentPackage()` 单因子不可靠（标准版可能返回 launcher），**但可作为"在 app 内"判断的补充**——如 app.launch 后探针判断"是否在 app 内"（重启恢复上次页面而非首页时，用 currentPackage 判断 app 在前台比页面特征更鲁棒）。页面探针仍用页面可见元素，不用 currentPackage 单因子。
- **失败处理**：探针不匹配/互斥/失效 → 走探针异常处理：查根因 → 按 algo_gen_autojs 重建 → algo_verify_probe 验证 → 通过才写；2次失败→上报。
