<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>读取, 写入, 转换与编辑 XLSX / XLS / CSV / ODS 表格文件, 支持图表, 模板填充与表格转图片, 内置查看器与文件管理器入口</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 语言 (Languages)

******

当前 README.md 支持以下语言:

- 简体中文 [zh-Hans] # 当前
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ar.md)

******

### 简介

******

3-Tally Sheet 是 AutoJs6 的表格插件, 也是不装 AutoJs6 也能单独使用的表格工具. 它读写 XLSX / XLSM, XLS, CSV / TSV 与 ODS 文件, 包括样式, 公式, 合并单元格, 条件格式, 数据有效性, 图片, 图表与加密工作簿, 还能在这些格式之间转换, 合并, 拆分与去重, 用模板填充数据生成报表, 或把表格画成图片; 内置的查看器与编辑器可以直接打开设备上的表格文件.

表格在插件内用 Apache POI 5.5.1 处理, ODS 文件由 SODS 1.10.1 读写, AutoJs6 宿主因此保持精简. AutoJs6 脚本通过全局模块 `xlsx` 读写表格, 数据按行块分批传输, 大文件可以流式读写; 查看器可以从 AutoJs6 文件管理器, 其他应用的 "打开方式" 或插件首页打开.

> AutoJs6 脚本的 `xlsx` 模块与文件管理器入口需要 AutoJs6 6.8.1 (内部版本号 6642) 或更高版本, 较旧的 AutoJs6 在插件中心会把本插件显示为不兼容; 查看器, 编辑器与工具箱不依赖 AutoJs6, 可以单独使用.

******

### 功能亮点

******

- 读取: XLSX / XLSM, XLS, CSV / TSV 与 ODS; 返回行数组或以首行为键的对象行, 数字, 文本, 布尔, 日期与空单元格各自保留类型, 也可以返回公式, 样式与按数字格式显示的文本.
- 写入与样式: 字体, 填充, 边框, 对齐与换行, 数字与日期格式, 列宽与行高, 合并单元格, 冻结窗格, 自动筛选, 超链接, 批注与图片.
- 公式: 写入公式后在保存时计算结果, 也可以全表重算; 读取时默认返回公式的计算结果.
- 条件格式与数据有效性: 单元格值, 表达式, 前 N 项, 重复值, 色阶, 数据条与图标集 (XLS 文件不支持后三种); 下拉列表, 数值, 日期, 文本长度与自定义公式校验.
- 大表: 超过 100 万个单元格的表格可以改用流式读取 (按批回调) 与流式写入 (行数不限).
- CSV: 自动识别编码 (含 GBK / GB18030 与 UTF-16) 与分隔符, 识别不出时 (例如很短的文件) 按设置页的读取默认编码 (出厂为 GB18030); 默认写出带 BOM 的 UTF-8, 用 Excel 直接打开不会乱码.
- 加密: 打开与写出带密码的 XLSX (Agile AES-256) 与 XLS (RC4) 工作簿, 也可以给已有文件加上或去掉密码.
- ODS (1.1.0 起): 读写 LibreOffice 等办公软件使用的 ODS 文件, 包括加密的文件与其中的图表, 较大的文件自动改为流式读取; ODS 与 XLSX 的功能不完全对应, 写入时丢失的内容以 `ODS_LOSSY` 警告列出 (见下文 "支持的格式").
- 图表 (1.1.0 起): 柱形图, 条形图, 折线图, 饼图, 圆环图, 面积图, 散点图, 雷达图与气泡图, 柱形图与条形图可以堆积或按百分比堆积; 脚本可以添加, 读取, 修改与删除 XLSX / XLSM 与 ODS 文件中的图表, 流式写入器也能添加图表.
- 模板填充 (1.1.0 起): 在 XLSX / XLSM, XLS 或 ODS 模板中用 `{{` 与 `}}` 包住的占位符标出要填的位置, 传入数据即生成报表; 支持按数组逐行复制 (块内公式随之扩展), 嵌套循环, 横向复制列组成交叉表, 按条件保留内容, 每项一个工作表与图片占位符.
- 表格转图片 (1.1.0 起): 把文件中的工作表或区域, 脚本中的行数组, 或已打开但尚未保存的工作簿画成 PNG, JPG 或 WebP 图片, 样式, 合并单元格, 图片与图表都按查看器的样子画出; 表格太大时自动分页输出多张图片.
- 查看器与编辑器: 显示样式, 条件格式, 超链接, 批注, 图片与图表, 冻结表头与首列, 双向滚动, 多个 sheet 切换, 排序与搜索, 可以把已用范围或选区导出为图片 (1.1.0 起); 可以编辑值, 公式, 行列, sheet, 样式, 列宽与行高, 连同样式复制粘贴单元格 (公式按新位置调整), 在选区上插入图表并编辑或删除图表 (1.1.0 起), 支持撤销与重做; 打开文件即可编辑, 右上角菜单的 "只读模式" 可以切换为只看不改, 左上角的侧边菜单可以另存为, 打开其他表格或最近文件 (1.1.0 起).
- 工具箱与文件管理器入口: 格式转换, 合并文件或 sheet, 拆分 sheet, CSV 转码, 去重, 模板填充与转为图片七个工具 (后两个 1.1.0 起), 耗时的任务在后台运行并在通知中显示进度, 向导可以给出效果相同的脚本代码 (1.1.0 起); AutoJs6 文件管理器可以直接用插件打开表格, 并提供转换 (1.1.0 起含转为 ODS 与转为图片), 合并, 拆分与 CSV 转码工具, 未授予所有文件访问权限时, 这些工具的结果以副本打开.
- 设置: 工具箱的输出目录, CSV 读取与写出的默认编码及 BOM, 启动器图标, 界面语言与主题, 检查更新.

#### 支持的格式

各格式的支持范围如下. 模板填充接受 XLSX / XLSM, XLS 与 ODS 模板, 输出格式按输出文件的扩展名; 转图片接受下表中的全部格式:

| 格式 | 脚本读写 | 查看与编辑 | 图表 | 说明 |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | 是 | 是 | 是 | XLSM 中的宏原样保留, 不执行 |
| XLS | 是 | 是 | 否 | 不支持色阶, 数据条与图标集; 加密方式为 RC4 |
| CSV / TSV | 是 | 是 | 否 | 只有值, 没有样式与公式; 自动识别编码与分隔符 |
| ODS | 是 (1.1.0 起) | 是 (1.1.0 起) | 是 (1.1.0 起) | 读写可能有损, 见下方说明; 流式写入器不支持 ODS |

ODS 文件经转换在插件内处理, 与 XLSX 的功能并不一一对应. 值, 公式, 常用样式 (字体, 颜色, 边框, 对齐与换行), 合并单元格, 列宽与行高, 冻结窗格, 批注, 图片与图表可以保留; 自定义数字格式, 超链接, 数据有效性, 自动筛选, 命名区域, 工作表保护, 单元格内部分文字的格式, 部分条件格式与图表细节在读写 ODS 时可能丢失. 脚本写入或保存 ODS 时, 丢失的内容在结果的 `warnings` 中以 `ODS_LOSSY` 逐类列出; 编辑器第一次覆盖某个 ODS 文件前会列出将要丢失的内容, 默认按钮是 "另存为". 加密的 ODS 可以读取 (LibreOffice 各版本的三种加密方式) 与写出 (LibreOffice 能打开; Excel 不能打开任何带密码的 ODS); 超出整体载入上限 (同一设备 XLSX 上限的一半) 的 ODS 自动改为流式读取.

******

### 使用方法

******

1. 从 [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases) 下载 APK 并安装. 所有 ABI 共用一个安装包.
2. 从启动器打开插件时, 按提示授予所有文件访问权限, 以便查看器与工具箱读写你选择的文件; 脚本处理文件不需要这项权限.
3. 如需在 AutoJs6 脚本或文件管理器中使用, 请把 AutoJs6 升级到 6.8.1 (内部版本号 6642) 或更高版本, 并确认插件中心中本插件已启用.

> 插件支持 Android 7.0 (API 24) 及以上设备. 唯一的原生库来自 Jetpack Compose, 已按 16 KB 内存页对齐, 因此所有 ABI 共用一个安装包.

******

### 兼容性

******

- Android 7.0 (API 24) 及以上, 所有 ABI 共用一个安装包 (约 6.9 MiB; 1.0.0 约 6.2 MiB, 增加的部分主要来自 ODS 引擎与图表, 模板填充, 转图片功能); 查看器, 编辑器与工具箱不依赖 AutoJs6.
- AutoJs6 脚本与文件管理器: 需要 AutoJs6 6.8.1 (内部版本号 6642) 或更高版本.
- 1.1.0 新增的脚本方法 (ODS 文件, `xlsx.fill`, `renderImage` 与图表方法) 同样需要上述 AutoJs6 版本; 新版 AutoJs6 搭配本插件 1.0.0 时, 这些方法报告 `UNSUPPORTED` 并提示升级插件.
- AutoJs6 打包的应用: 需由 AutoJs6 6.8.1 (内部版本号 6642) 或更高版本打包, 运行的设备上需安装本插件. 打包时自动加入 `org.autojs.plugin.xlsx.permission.RUNTIME` 权限: Rhino 项目总会加入, Node.js 项目 (声明了 `files` 或未限制能力) 与 Bun 项目 (声明了 `xlsx.control`) 也会加入, 无需在 `project.json` 中手动添加.
- Node.js: 需要 Node.js Runtime 插件 2.2.0 及以上, 用 `require('autojs6:xlsx')` 加载; 项目在 `project.json` 的 `node.permissions` 中声明 `files`, 写文件另需 `files.write`, 打开查看器另需 `ui`.
- Bun: 需要 Bun Runtime 插件 0.23.0 及以上 (Android 13 及以上), 通过 `host.xlsx` 使用; 在 Bun Runtime 的设置页开启 `xlsx.control`.
- 已测试的设备: Android 7.0 模拟器 (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72 与 Android 13 模拟器, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### 脚本 API

******

脚本通过全局模块 `xlsx` (也可写作 `$xlsx`) 使用这些功能 (完整说明见 AutoJs6 文档的 [xlsx 模块](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)):

```javascript
let rows = xlsx.read("./orders.xlsx", { sheet: "Sheet1" });
let items = xlsx.read("./orders.xlsx", { header: true, range: "A1:F200" });
console.log(rows.length, items[0].name, items[0].date instanceof Date);

xlsx.write("./report.xlsx", [
    ["Item", "Qty", "Price", "Total"],
    ["Pen", 3, 1.5, { f: "B2*C2" }],
    ["Book", 2, 12, { f: "B3*C3" }],
], { header: true, styles: { header: { font: { bold: true }, fill: "#DDEBF7" } }, columnWidths: "auto", freeze: { rows: 1 } });

let wb = xlsx.open("./report.xlsx");
wb.sheet(1).addConditionalFormat("D2:D3", { type: "cellIs", operator: "gt", value: 10, style: { font: { color: "#C00000" } } });
wb.save();
wb.close();

let big = xlsx.open("./big.xlsx", { mode: "stream" });
big.sheet(1).eachRow((batch, startRow) => console.log(startRow, batch.length), { batch: 1000 });
big.close();

xlsx.convert("./orders.xlsx", "./orders.csv", { encoding: "GBK" });
xlsx.view("./report.xlsx", { title: "Report" }).on("select", (e) => console.log(e.row, e.values));

let charts = xlsx.open("./report.xlsx");
charts.sheet(1).addChart({ type: "column", title: "Total", categories: "A2:A3", series: [{ name: "D1", values: "D2:D3" }], anchor: "F2:M18" });
charts.save();
charts.close();
xlsx.convert("./report.xlsx", "./report.ods");
xlsx.renderImage("./report.xlsx", "./report.png", { range: "A1:D3", scale: 2 });
xlsx.fill("./invoice-template.xlsx", "./invoice.xlsx", { no: "A-1", items: [{ name: "Pen", qty: 3 }, { name: "Book", qty: 2 }] });
```

- 便捷层 (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt` 等) 每次调用自行打开与关闭文件; 对象层 `xlsx.open`, `xlsx.create` 与 `xlsx.createWriter` 返回可以多次操作的工作簿或流式写入器, 每个脚本最多同时打开 16 个.
- 每个方法都有阻塞形态与返回 Promise 的 `xxxAsync` 形态; Async 形态接受 `onProgress` 并可以 `cancel()`, 脚本停止时宿主关闭它打开的全部工作簿.
- 路径相对脚本工作目录解析, 由 AutoJs6 打开后交给插件, 因此脚本处理文件不需要插件的存储权限; 未指定输出路径的工具操作写到 `/sdcard/Documents/3-Tally Sheet/`.
- `xlsx.view(pathOrRows, options)` 打开查看器并返回会话对象, 可以监听选中行与关闭事件, 也可以用 `update(rows)` 刷新内容.
- 1.1.0 新增: `xlsx.fill(template, output, data, options)` 按模板生成文件; `xlsx.renderImage(source, output, options)` 与 `sheet.renderImage(output, options)` 把表格画成图片, 不给输出路径时返回 `Image` 对象; `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart` 与 `writer.addChart` 处理图表. 写入 ODS 时, 丢失的内容在结果的 `warnings` 中以 `ODS_LOSSY` 列出.
- 失败时抛出 `XlsxError`, 其 `code` 为稳定的错误码, 例如 `PASSWORD_REQUIRED`, `WRONG_PASSWORD` 或 `LIMIT_EXCEEDED`.

******

### 常见问题

******

#### 不装 AutoJs6 能用吗?

可以. 查看器, 编辑器与工具箱都能单独使用, 只有在脚本中读写表格时才需要 AutoJs6.

#### 能打开多大的表格?

整体载入 (查看器, 编辑器与便捷层) 的上限是 100 万个单元格, 超出时报告 `LIMIT_EXCEEDED`; 流式读写不受这个上限约束, 更大的文件请用 `xlsx.open(path, { mode: "stream" })` 与 `xlsx.createWriter` 处理.

#### 宏 (VBA) 会被执行吗?

不会. XLSM 文件可以读取, 保存与另存时原样保留宏, 但插件不执行也不编辑宏.

#### ODS 文件会丢失内容吗?

可能会. ODS 与 XLSX 的功能不完全对应, 自定义数字格式, 超链接, 数据有效性等内容保存到 ODS 时会丢失, 完整清单见 "支持的格式". 编辑器第一次覆盖 ODS 文件前会列出这些内容, 需要保留时请另存为 XLSX.

#### 转图片时报告 `LIMIT_EXCEEDED` 怎么办?

一张图片至多 1600 万像素, 每边至多 16384 像素. 可以缩小 `scale`, 用 `range` 只画需要的区域, 或给出 `pages` 自动分页 (至多 200 页); 错误消息会给出能放下的最大 `scale`.

#### 为什么文件管理器工具的结果打开后标着 "副本"?

插件没有所有文件访问权限时, 不能直接打开文件管理器中的结果文件, 于是复制一份打开. 副本与其他文件一样打开即可编辑, 但改动只能用侧边菜单的 "另存为" 保存为新文件, 原结果不会被改写. 在插件中授予所有文件访问权限后, 结果会直接打开, "保存" 写回结果文件本身.

******

### 权限与安全

******

插件在设计上尽量收窄权限面:

- 受保护的入口: 能力服务, 文件管理器入口服务与激活入口都受 AutoJs6 插件权限 (`org.autojs.permission.PLUGIN`) 保护, 其他应用无法直接调用.
- 存储: 脚本处理的文件由 AutoJs6 打开后以文件描述符交给插件; 所有文件访问权限只用于你在插件界面中打开或保存的文件.
- 宏与外部内容: 不执行 VBA 宏, 不刷新外部链接与外部数据; 打开文件时检查压缩比例与条目大小, 防止压缩炸弹耗尽内存.
- 网络: 只用于检查更新; 1.1.0 新增的功能都在设备上完成.

******

### 引擎与依赖

******

表格引擎是 Apache POI 5.5.1 (连同 XMLBeans, Apache Commons 与 aalto-xml), ODS 文件由 SODS 1.10.1 读写, 全部打包在插件 APK 中:

- 重定位: Android 没有 `javax.xml.stream` (StAX), 构建时用 Shadow 把 POI 依赖的 StAX API 重定位到 `io.github.supermonster003.shaded.javax.xml.stream`, 由 aalto-xml 实现; 产物 `libs/poi-shaded-5.5.1.jar` 可以由 `poi-shaded` 模块重建并逐字节比对. SODS 的 StAX 引用同样改写到这个包名, 产物 `libs/sods-shaded-1.10.1.jar` 由 `sods-shaded` 模块重建并比对.
- 原生库: POI, SODS 及其依赖都是纯 Java, 不含原生库; APK 中唯一的原生库来自 Jetpack Compose.
- ODS 加密: 读取 LibreOffice 写出的三种加密 (AES-256-CBC 或 Blowfish 加 PBKDF2, 以及整包 AES-256-GCM 加 Argon2id), 写出使用 AES-256-CBC 加 PBKDF2; 设备缺少某种算法时报告 `UNSUPPORTED` 并写明算法名.
- 包体: R8 只保留表格用到的 POI 类与 OOXML schema, POI 让 release APK 增大约 2.7 MB (路线图附录 F 记录了实测数据).
- 日志与临时文件: POI 的日志只把 warn 及以上级别转到 Android 日志; 流式写入的临时文件放在插件缓存目录, 写完即删除.

******

### 插件接口

******

以下信息面向 AutoJs6 宿主与插件开发者, 宿主通过这些标识发现插件并完成能力协商:

```text
application id: io.github.supermonster003.autojs6.plugin.three.tally.sheet
plugin id: three-tally-sheet
engine: xlsx
variant: default
info service: org.autojs.plugin.INFO (category three-tally-sheet)
capability service: org.autojs.plugin.XLSX (category xlsx)
viewer activity: org.autojs.plugin.XLSX_VIEWER_OPEN, android.intent.action.VIEW (csv, tsv, xls, xlsx, xlsm, ods)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6642
spreadsheet engine: Apache POI 5.5.1, javax.xml.stream relocated to io.github.supermonster003.shaded.javax.xml.stream
ods engine: SODS 1.10.1, its StAX references relocated to the same package
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 开发路线图

******

功能规划, 设计决策与完成情况以可勾选清单记录在 ROADMAP.md 中. 未勾选的条目没有实施.

- [查看 ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### 发行历史

******

#### v1.1.2

_2026/12/05_

- `修复` 插件跟随 AutoJs6, 而 AutoJs6 的夜间模式设为跟随系统时, 系统切换深浅色之后的第一次冷启动, 启动画面仍按切换前的深浅色显示, 打开后再跳成正确的外观. 现在启动画面随系统一起改变 (Android 12 及以上)
- `优化` 指向 autojs6.com 的链接改为 GitHub 上的地址 (该域名将于 2027 年 3 月到期)

#### v1.1.1

_2026/12/01_

- `修复` 插件外观与系统深浅色不同时 (例如系统是浅色, 插件跟随 AutoJs6 用深色), 冷启动的启动画面先按系统的深浅色显示, 打开后再跳成插件的外观. 现在插件会把外观告诉系统, 在 Android 12 及以上从安装后的第二次启动起, 启动画面直接使用插件的外观 (Android 11 及以下的启动画面仍按系统深浅色)

#### v1.1.0

_2026/11/22_

- `提示` 1.1.0 新增的脚本功能 (ods 文件, 模板填充, 表格转图片与图表) 需要 AutoJs6 6.8.1 (内部版本号 6642) 或更高版本; 新版 AutoJs6 搭配本插件 1.0.0 时, 这些方法报告 UNSUPPORTED 并提示升级插件
- `提示` ods 与 xlsx 的功能不完全对应: 自定义数字格式, 超链接, 数据有效性等内容保存到 ods 时会丢失 (完整清单见 README 的 "支持的格式" 一节); 编辑器第一次覆盖 ods 文件前会列出这些内容, 需要保留时请另存为 xlsx
- `提示` 新功能的脚本用法见 [AutoJs6 文档的 xlsx 模块](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `新增` ods 文件 (LibreOffice 等办公软件使用的格式): 脚本, 查看器与编辑器都能打开与保存, 包括加密的文件 (LibreOffice 各版本的加密方式) 与其中的图表; 较大的 ods 自动改为流式读取, 查看器分页显示; xlsx, xls, csv 等格式与 ods 之间可以互相转换
- `新增` 图表: 脚本可以添加, 读取, 修改与删除 xlsx, xlsm 与 ods 文件中的图表, 共 8 种 (柱形图与条形图, 折线图, 饼图, 圆环图, 面积图, 散点图, 雷达图, 气泡图; 柱形图与条形图可以堆积或按百分比堆积), 系列可以引用其他工作表; 流式写入器也能添加图表; xlsx 与 ods 之间转换时图表一并转换
- `新增` 查看器显示工作表中的图片与图表 (按文件中的数据画出, 三维图表按二维画出, 不支持的类型画出占位框), 长按图片可以 "保存图片"
- `新增` 编辑器: 选中区域后 "插入图表" (8 种类型, 对话框中可以预览), 选中图表后可以编辑或删除, 都能撤销与重做; xls 与 csv 文件不支持图表
- `新增` 模板填充 (xlsx.fill): 在 xlsx, xlsm, xls 或 ods 模板中用 `{{` 与 `}}` 包住的占位符标出要填的位置, 传入数据即生成报表; 支持按数组逐行复制 (块内公式随之扩展), 嵌套循环, 横向复制列组成交叉表, 按条件保留或删除内容, 每项生成一个工作表, 以及图片占位符; 缺少的值可以留空, 保留占位符或报错
- `新增` 表格转图片 (xlsx.renderImage 与 sheet.renderImage): 把文件中的工作表 (可以指定区域), 脚本中的行数组, 或已打开但尚未保存的工作簿画成 png, jpg 或 webp 图片, 样式, 合并单元格, 图片与图表都按查看器的样子画出; 表格太大时可以按行数或高度自动分页, 输出多张图片; 不给输出路径时返回 Image 对象, 可以交给 images 模块处理
- `新增` Node.js (Node.js Runtime 2.2.0 及以上) 与 Bun (Bun Runtime 0.23.0 及以上) 脚本同样可以使用以上新方法, 均返回 Promise
- `新增` 查看器侧边菜单新增 "导出为图片": 把当前工作表的已用范围或选区画成图片, 可以选择缩放, 行列表头与格式, 保存到 Documents/3-Tally Sheet/ 或分享; 超出图片尺寸上限时可以改为分页
- `新增` 工具箱新增 "填充模板" 与 "转换为图片" 两个向导: 前者选择模板与 JSON 数据文件生成报表, 并可选择缺少的值如何处理; 后者把工作表或其中的范围画成 png, jpg 或 webp 图片, 可以分页, 结果页可以预览
- `新增` AutoJs6 文件管理器中的表格工具新增 "转换为 ods" 与 "转换为图片" (按 2 倍缩放画出已用范围, 一张放不下时按行分页); 原有的转换, 合并与拆分工具也接受 ods 文件, 工具箱的向导也可以输出 ods
- `新增` 工具箱的七个向导, 查看器的 "导出为图片" 与编辑器的 "插入图表" 对话框提供 "脚本代码": 给出效果相同的 xlsx 调用, 可以复制, 也可以 "在 AutoJs6 中新建脚本"
- `新增` 查看器打开表格后直接可以编辑, 不再需要先点 "编辑"; 右上角菜单新增 "只读模式": 勾选后内容不能修改, 仍可以选择区域, 复制, 搜索, 冻结窗格与导出为图片, 未保存的更改会保留; 不能编辑的文件 (超过 20 MiB 或 100 万个单元格的文件, 脚本显示的表格等) 自动以只读模式打开并说明原因, csv 在内存允许的范围内也都整份载入后直接可以编辑, 较大的文件载入时显示进度, 可以按返回键取消, 超出范围时同样以只读模式打开并说明原因; 插件有所有文件访问权限时, 从系统 "文件" 应用打开的表格也能直接保存, 不再只能另存
- `新增` 查看器左上角新增侧边菜单: 另存为, 导出为图片, 打开表格, 最近文件 (直接列出最近的 5 个, 也可以查看全部, 逐个移除或清空), 首页, 设置与退出; 在查看器中打开过的文件也会记入最近文件, 切换文件前有未保存的更改时会先询问
- `修复` xls 文件中条件格式与数据有效性的公式会错位: 本插件写出的规则在 Excel 中作用到别的单元格 (例如为 B2:B11 设置的 MOD(B2,2)=0 在 Excel 中成了 MOD(C3,2)=0), 读取 Excel 保存的 xls 时含相对引用的公式变成无法识别的文本; 现在写入与读取的公式都与 Excel 一致. 1.0.0 写出的 xls 读回的是 Excel 中实际生效的公式, 如有需要请重新设置这些规则
- `修复` 在 xls 文件中插入或删除列后再写入单元格, 被移动的单元格可能在保存后丢失 (例如插入列后在新列中填入数据, 右侧移过去的单元格被顶掉), 改变被移动单元格的类型 (例如把数字改为文本) 后保存, 读回的也仍是旧值; 脚本中的插入 / 删除列与查看器的编辑器都会如此
- `修复` 在 xls 文件中使用 IFERROR, SUMIFS, COUNTIFS, IFS, CONCAT 等 Excel 2007 及以后加入的函数时, Excel 打开后显示 #NAME?, LibreOffice 显示 #ADDIN?; 现在按 Excel 的方式写入, 已有的 xls (包括 1.0.0 写出的) 再次保存时也会修正. xlsx 文件中 STDEV.S, IFS, CONCAT 等较新的函数此前缺少 Excel 要求的前缀, Excel 打开时提示文件需要修复, 现在一并补上. 读回的公式中这些函数名前带有 _xlfn. 前缀, 与 Excel 保存的文件一致
- `修复` 用 clearRules 清除 xlsx 文件中条件格式或数据有效性区域的左上部分后, 剩余区域的规则会检查别的单元格 (例如 A1:A10 上的 A1>0 清除 A1:A3 后, A4 检查的是 A1); 查看器显示作用于多个区域的 xlsx 条件格式时, 部分区域也按错误的单元格判断
- `修复` xls 文件中条件格式与数据有效性的公式还有几处会错位: 另存为其他格式, 格式转换, 合并与拆分文件时复制的数据有效性; 查看器的编辑器检查输入时依据的数据有效性 (xlsx 中作用于多个区域的数据有效性也是如此); 插入或删除行列后, 条件格式中的区域引用与指向其他工作表的引用 (此前会错位或变成 #REF!). 现在都已修正
- `修复` Excel 保存的 xls 文件中, 条件格式设置的填充色读不出来, 查看器也不显示 (Excel 记录填充色的方式与本插件写入的方式不同)
- `修复` 插入或删除行列后, xls 文件中的数据有效性此前留在原来的单元格上, 不跟着移动; xlsx 文件中数据有效性的公式不跟着移动, 其他工作表中指向该表的条件格式也不更新. 现在两种格式的条件格式与数据有效性都按 Excel 的方式移动区域与公式
- `修复` 在条件格式或数据有效性所在的工作表插入列时, 规则中指向其他工作表的相对引用现在与 Excel 一样随规则一起右移 (例如 D6:D8 中的 D6>Other!B6 变为 E6:E8 中的 E6>Other!C6); 插入或删除行以及删除列时, 这类引用仍指向原来的单元格
- `修复` 在 xls 文件的条件格式, 数据有效性与定义名称中使用 IFERROR, SUMIFS, STDEV.S 等 Excel 2007 及以后加入的函数时, Excel 此前算不出结果, 条件格式与数据有效性因此不起作用; 现在按 Excel 的方式写入, 已有的 xls 再次保存时也会修正. xlsx 文件的条件格式与数据有效性中 STDEV.S 等较新的函数此前缺少 Excel 要求的前缀, Excel 打开时提示文件需要修复, 现在一并补上
- `修复` 用 createWriter 写出的 xlsx 文件 (以及部分其他程序生成的文件) 中的文字此前改不动: 用 xlsx.open 打开后 set 再保存, 读回的仍是旧文字, 模板填充也不替换其中的占位符, 在查看器的编辑器中修改后保存也是如此; 现在都能正常修改
- `修复` Excel 把公式指向其他工作表的条件格式与数据有效性另存在 xlsx 文件的扩展部分, 此前插件读不到这些规则: getRules 不返回, 查看器不显示其格式, 编辑器不按其检查输入, 也不提供其中的下拉列表, 插入或删除行列时不跟着移动, clearRules 清除不了, 格式转换, 合并与拆分文件时不复制, 另存为 ods 时也不列入会丢失的内容. 现在与其他规则一样处理, 保存时仍按 Excel 的方式存放
- `修复` 缺少样式部分的 ods 文件 (例如手写的或部分工具生成的最简 ods) 此前读出 0 个工作表, 被当成空文件; 现在照常读取. LibreOffice 与 Excel 保存的 ods 不受影响
- `修复` 重命名或删除工作表后, 其他工作表中指向该表的条件格式与数据有效性此前不更新: 重命名后仍写着旧表名, 删除后仍指向不存在的工作表; 重命名时, 其他工作表上的图表与仅在其他工作表内有效的名称同样不更新, 新表名含空格等字符时, 该表自身图表中的引用也会写错. 现在与 Excel 一样, 重命名时改为新表名 (需要时加引号), 删除时改为 #REF! (图表也是如此); 脚本, 编辑器与模板填充都按此处理
- `修复` AutoJs6 的语言, 夜间模式或主题色与系统设置不同时, 插件的界面打开后会立即重新载入一次 (界面闪动一下; 脚本用 xlsx.view 打开的查看器此时短暂报告为不可见, 紧接着用 xlsx.view 替换它会失败); 现在按上次读到的 AutoJs6 外观直接打开, 不再重新载入
- `优化` 发行历史页改为按版本展开或收起: 收起时显示日期与各类别的条目数, 展开后每个类别只标注一次, 可一次展开或收起全部, 打开时展开最新版本; 页面标题由 "版本历史" 改为 "发行历史", 子标题为插件名称, 设置页 "关于" 分区与更新对话框中的入口也随之改名
- `优化` 发行历史页中的链接显示为可点按的链接文字, 点按后在浏览器中打开, 不再显示链接的原始写法
- `优化` 在工具箱的格式转换, csv 转码或文件管理器中选择 GB18030 编码时, 提示一次新版 Excel 打开不带 BOM 的 csv 会显示乱码, 以及在 Excel 中正确打开的方法
- `优化` 编辑器保存后的 "已保存, 请注意" 提示, 以及工具箱结果页, 查看器 "导出为图片" 和文件管理器工具页列出的注意事项, 改为按界面语言显示 (此前列出英文原文); 脚本得到的 warnings 仍是英文
- `依赖` 附加 SODS 版本 1.10.1 (ods 引擎, 所需的 StAX 接口经重定位后与 Apache POI 共用)

##### 更多发行历史可参阅

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hans.md)

******

### 构建

******

本节面向希望从源码构建插件的开发者.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\verify_poi_shaded.py
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_fixtures.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### 许可

******

项目代码使用 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE). 第三方组件与数据的许可见第三方声明.

- [第三方声明 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### 相关链接

******

- AutoJs6 项目: https://github.com/SuperMonster003/AutoJs6
