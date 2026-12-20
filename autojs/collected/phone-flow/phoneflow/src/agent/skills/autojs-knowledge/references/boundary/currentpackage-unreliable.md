# ⚠️ AutoJS 标准版 currentPackage() 不可靠 — 前台 App 判定勿用它

> 2026-08-09 实测（高德地图 test0）：设备实际在高德地图内，`currentPackage()` 却返回 `com.hihonor.android.launcher`（桌面）。

## 现象

cap_fun_execute 45（打开高德地图）返回 `ok:true` 但内置探针 verify=NO。`currentPackage()` 直查返回 launcher，看似"设备打不开 App"。但 probe-plane 权威裁决（XML 根节点 `packageName="com.autonavi.minimap"` + 可见文本=剧集详情页）证明设备**确实在高德地图内**——是 `currentPackage()` 误报。

## 权威裁决链（probe 结果矛盾时）

| 数据源 | 可靠性 | 说明 |
|--------|--------|------|
| probe-plane XML 根节点 `packageName` | ✅ 权威 | 设备端 UI 树真实前台包名，最终裁决 |
| probe-plane `visibleTexts` | ✅ 可靠 | 与包名交叉印证当前页面 |
| probe-line / app 探针（元素+包名双重） | ⚠️ 参考 | 可能命中离屏/ViewPager 缓存节点 |
| `currentPackage()` 直查 | ❌ 不可靠 | AutoJS 标准版误报（实测在高德地图内返回 launcher） |

## 设计教训

- **fun 探针（l2_probe）不要用 `currentPackage()` 判 App 前台**（fun45 探针 `currentPackage().indexOf("com.autonavi.minimap")>=0` 因此被删除）。
- 改用**页面可见元素/文本**做前台判定（如 app 探针的 `id("ksad_fragment_container")` 或底部 Tab `select_tab_text` 双重判断）。
- 探针结果互相矛盾时，以 probe-plane 裁决为准，不要轻易下"设备坏了/脚本没执行"结论。
