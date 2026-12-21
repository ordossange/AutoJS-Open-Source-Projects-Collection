<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Read, write, convert and edit XLSX / XLS / CSV / ODS spreadsheet files, with charts, template filling and rendering sheets to images, a built-in viewer and file manager entries</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Languages

******

The README.md file is currently available in the following languages:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-TW.md)
- English [en] # current
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ar.md)

******

### Introduction

******

3-Tally Sheet is the spreadsheet plugin of AutoJs6 and also a spreadsheet tool that works without AutoJs6. It reads and writes XLSX / XLSM, XLS, CSV / TSV and ODS files, including styles, formulas, merged cells, conditional formatting, data validation, pictures, charts and encrypted workbooks, and it converts, merges, splits and deduplicates between these formats, fills templates with data to generate reports, or renders spreadsheets as images; the built-in viewer and editor open spreadsheet files on the device directly.

Spreadsheets are processed inside the plugin with Apache POI 5.5.1, and ODS files are read and written by SODS 1.10.1, which keeps the AutoJs6 host lean. AutoJs6 scripts read and write spreadsheets through the global module `xlsx`; data travels in row blocks, and large files can be read and written as streams. The viewer opens from the AutoJs6 file manager, from "Open with" in other apps or from the plugin home screen.

> The `xlsx` module of AutoJs6 scripts and the file manager entries require AutoJs6 6.8.1 (internal build 6642) or later; older AutoJs6 versions show the plugin as incompatible in the Plugin Center. The viewer, the editor and the toolbox do not depend on AutoJs6 and work on their own.

******

### Features

******

- Reading: XLSX / XLSM, XLS, CSV / TSV and ODS; returns row arrays or object rows keyed by the first row, keeps numbers, text, booleans, dates and empty cells as their own types, and can also return formulas, styles and text rendered with the number format.
- Writing and styles: fonts, fills, borders, alignment and wrapping, number and date formats, column widths and row heights, merged cells, frozen panes, auto filters, hyperlinks, comments and pictures.
- Formulas: results of written formulas are calculated when saving, and whole workbooks can be recalculated; reading returns the calculated results of formulas by default.
- Conditional formatting and data validation: cell value, expression, top N, duplicate values, color scales, data bars and icon sets (the last three are not supported in XLS files); drop-down lists, number, date, text length and custom formula rules.
- Large sheets: sheets with more than 1 million cells can switch to streaming reads (batch callbacks) and streaming writes (no row limit).
- CSV: detects the encoding (including GBK / GB18030 and UTF-16) and the delimiter automatically, and uses the default read encoding of the settings page (GB18030 out of the box) when the encoding cannot be told, for example in a very short file; writes UTF-8 with a BOM by default, so Excel opens the file without garbled text.
- Encryption: opens and writes password-protected XLSX (Agile AES-256) and XLS (RC4) workbooks, and can add a password to an existing file or remove it.
- ODS (since 1.1.0): reads and writes the ODS files used by LibreOffice and other office suites, including encrypted files and the charts in them, and switches to streaming reads automatically for larger files; ODS and XLSX features do not fully match, and content lost on writing is listed in `ODS_LOSSY` warnings (see "Supported formats" below).
- Charts (since 1.1.0): column, bar, line, pie, doughnut, area, scatter, radar and bubble charts, with column and bar charts stacked or 100% stacked; scripts can add, read, modify and delete charts in XLSX / XLSM and ODS files, and the streaming writer can add charts too.
- Template filling (since 1.1.0): mark the places to fill in an XLSX / XLSM, XLS or ODS template with placeholders enclosed in `{{` and `}}`, pass the data, and a report is generated; supports copying rows per array item (formulas in the block expand with them), nested loops, copying column groups sideways to build cross tables, keeping content by condition, one sheet per item and image placeholders.
- Rendering sheets to images (since 1.1.0): draws sheets or ranges in a file, row arrays in a script, or a workbook that is open but not yet saved as PNG, JPG or WebP images, with styles, merged cells, pictures and charts drawn as the viewer shows them; a sheet that is too large is split into pages automatically and output as several images.
- Viewer and editor: shows styles, conditional formatting, hyperlinks, comments, pictures and charts, with a frozen header row and first column, two-way scrolling, switching between sheets, sorting and search, and exports the used range or the selection as an image (since 1.1.0); edits values, formulas, rows and columns, sheets, styles, column widths and row heights, copies and pastes cells with their styles (formulas follow the new position), inserts charts on a selection and edits or deletes charts (since 1.1.0), with undo and redo; files open ready to edit, "Read-only mode" in the top-right menu switches to viewing only, and the side menu at the top left saves as, opens another spreadsheet or a recent file (since 1.1.0).
- Toolbox and file manager entries: seven tools for format conversion, merging files or sheets, splitting sheets, CSV re-encoding, deduplication, template filling and rendering to images (the last two since 1.1.0), with long tasks running in the background and progress shown in a notification, and the wizards can give the script code that does the same (since 1.1.0); the AutoJs6 file manager opens spreadsheets with the plugin directly and offers the conversion (including conversion to ODS and to images since 1.1.0), merge, split and CSV re-encoding tools. Without all files access, their results open as a copy.
- Settings: output folder of the toolbox, default encodings for reading and writing CSV and the BOM, launcher icon, interface language and theme, and update checks.

#### Supported formats

The support for each format is as follows. Template filling accepts XLSX / XLSM, XLS and ODS templates, with the output format taken from the extension of the output file; rendering to images accepts every format in the table below:

| Format | Script read / write | View and edit | Charts | Notes |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | Yes | Yes | Yes | Macros in XLSM are kept unchanged and never run |
| XLS | Yes | Yes | No | No color scales, data bars or icon sets; encryption uses RC4 |
| CSV / TSV | Yes | Yes | No | Values only, without styles or formulas; the encoding and the delimiter are detected automatically |
| ODS | Yes (since 1.1.0) | Yes (since 1.1.0) | Yes (since 1.1.0) | Reading and writing may lose content, see the note below; the streaming writer does not support ODS |

ODS files are converted to be processed inside the plugin, and their features do not map one to one onto those of XLSX. Values, formulas, common styles (font, color, borders, alignment and wrapping), merged cells, column widths and row heights, frozen panes, comments, pictures and charts can be kept; custom number formats, hyperlinks, data validation, auto filters, named ranges, sheet protection, formatting of parts of a cell's text, some conditional formats and chart details may be lost when reading or writing ODS. When a script writes or saves ODS, the lost content is listed by kind in `warnings` of the result as `ODS_LOSSY`; before the editor overwrites an ODS file for the first time, it lists the content that will be lost, and the default button is "Save as". Encrypted ODS files can be read (the three encryption methods of the LibreOffice versions) and written (LibreOffice opens them; Excel cannot open any password-protected ODS); ODS files beyond the whole-loading limit (half the XLSX limit on the same device) switch to streaming reads automatically.

******

### Usage

******

1. Download the APK from [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases) and install it. There is a single package for every ABI.
2. When you open the plugin from the launcher, grant all files access when asked, so that the viewer and the toolbox can read and write the files you choose; scripts do not need this permission to process files.
3. To use it in AutoJs6 scripts or the file manager, update AutoJs6 to 6.8.1 (internal build 6642) or later and make sure the plugin is enabled in the Plugin Center.

> The plugin supports devices running Android 7.0 (API 24) or later. Its only native library comes from Jetpack Compose and is aligned to 16 KB memory pages, so a single package serves every ABI.

******

### Compatibility

******

- Android 7.0 (API 24) and later, a single package for every ABI (about 6.9 MiB; about 6.2 MiB in 1.0.0, the increase coming mainly from the ODS engine and the chart, template filling and image rendering features); the viewer, the editor and the toolbox do not depend on AutoJs6.
- AutoJs6 scripts and file manager: require AutoJs6 6.8.1 (internal build 6642) or later.
- The script methods added in 1.1.0 (ODS files, `xlsx.fill`, `renderImage` and the chart methods) require the same AutoJs6 version as above; when a newer AutoJs6 is paired with version 1.0.0 of this plugin, these methods report `UNSUPPORTED` and prompt to update the plugin.
- Apps packaged by AutoJs6: must be packaged by AutoJs6 6.8.1 (internal build 6642) or later, and this plugin must be installed on the device that runs them. Packaging adds the permission `org.autojs.plugin.xlsx.permission.RUNTIME` automatically: always to Rhino projects, and to Node.js projects (that declare `files` or do not restrict capabilities) and Bun projects (that declare `xlsx.control`); `project.json` needs no entry for it.
- Node.js: requires the Node.js Runtime plugin 2.2.0 or later, loaded with `require('autojs6:xlsx')`; the project declares `files` in `node.permissions` of `project.json`, plus `files.write` to write files and `ui` to open the viewer.
- Bun: requires the Bun Runtime plugin 0.23.0 or later (Android 13 and later), used through `host.xlsx`; turn on `xlsx.control` on the settings screen of Bun Runtime.
- Tested devices: Android 7.0 emulator (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72 and Android 13 emulator, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### Script API

******

Scripts use these features through the global module `xlsx` (also available as `$xlsx`) (full reference: the [xlsx module](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx) in the AutoJs6 documentation):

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

- The convenience layer (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt` and more) opens and closes the file on every call; the object layer `xlsx.open`, `xlsx.create` and `xlsx.createWriter` returns workbooks or streaming writers for repeated operations, with at most 16 open at a time per script.
- Every method has a blocking form and an `xxxAsync` form that returns a Promise; the Async form accepts `onProgress` and can be cancelled with `cancel()`, and the host closes every workbook a script opened when the script stops.
- Paths resolve against the working directory of the script and are opened by AutoJs6 before they reach the plugin, so scripts do not need the storage permission of the plugin; tool operations without an output path write to `/sdcard/Documents/3-Tally Sheet/`.
- `xlsx.view(pathOrRows, options)` opens the viewer and returns a session object that reports row selection and close events and refreshes its content with `update(rows)`.
- Added in 1.1.0: `xlsx.fill(template, output, data, options)` generates a file from a template; `xlsx.renderImage(source, output, options)` and `sheet.renderImage(output, options)` draw spreadsheets as images and return an `Image` object when no output path is given; `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart` and `writer.addChart` handle charts. When writing ODS, the lost content is listed in `warnings` of the result as `ODS_LOSSY`.
- Failures throw `XlsxError`, whose `code` is a stable error code such as `PASSWORD_REQUIRED`, `WRONG_PASSWORD` or `LIMIT_EXCEEDED`.

******

### FAQ

******

#### Can I use it without AutoJs6?

Yes. The viewer, the editor and the toolbox work on their own. AutoJs6 is only needed when scripts read or write spreadsheets.

#### How large can a spreadsheet be?

Loading a whole workbook (the viewer, the editor and the convenience layer) is limited to 1 million cells and reports `LIMIT_EXCEEDED` beyond that; streaming reads and writes are not bound by this limit, so use `xlsx.open(path, { mode: "stream" })` and `xlsx.createWriter` for larger files.

#### Are macros (VBA) executed?

No. XLSM files can be read, and saving keeps their macros unchanged, but the plugin neither runs nor edits macros.

#### Do ODS files lose content?

They may. ODS and XLSX features do not fully match, and custom number formats, hyperlinks, data validation and other content are lost when saved to ODS; the full list is in "Supported formats". Before the editor overwrites an ODS file for the first time, it lists this content; to keep it, save as XLSX instead.

#### What if rendering to an image reports `LIMIT_EXCEEDED`?

An image has at most 16 million pixels and at most 16384 pixels on each side. Reduce `scale`, draw only the needed area with `range`, or give `pages` to split into pages automatically (at most 200 pages); the error message gives the largest `scale` that fits.

#### Why does a result of a file manager tool open as a "Copy"?

Without all files access, the plugin cannot open the result file in the file manager directly, so it makes a copy and opens that. The copy opens ready to edit like any other file, but changes can only be saved to a new file with "Save as" in the side menu, and the original result is never rewritten. Once all files access is granted in the plugin, results open directly and "Save" writes the result file itself.

******

### Permissions and security

******

The plugin keeps its permission surface as small as possible:

- Protected entry points: the capability service, the file manager entry service and the activation entry are protected by the AutoJs6 plugin permission (`org.autojs.permission.PLUGIN`), so other apps cannot call them directly.
- Storage: files processed by scripts are opened by AutoJs6 and handed to the plugin as file descriptors; all files access is only used for the files you open or save in the plugin screens.
- Macros and external content: VBA macros are never executed, and external links and external data are never refreshed; opening a file checks compression ratios and entry sizes so that zip bombs cannot exhaust memory.
- Network: only used to check for updates; the features added in 1.1.0 all run on the device.

******

### Engine and dependencies

******

The spreadsheet engine is Apache POI 5.5.1 (with XMLBeans, Apache Commons and aalto-xml), and ODS files are read and written by SODS 1.10.1, all packaged in the plugin APK:

- Relocation: Android has no `javax.xml.stream` (StAX), so the build relocates the StAX API that POI depends on to `io.github.supermonster003.shaded.javax.xml.stream` with Shadow and implements it with aalto-xml; the artifact `libs/poi-shaded-5.5.1.jar` can be rebuilt from the `poi-shaded` module and compared byte for byte. The StAX references of SODS are rewritten to the same package, and the artifact `libs/sods-shaded-1.10.1.jar` is rebuilt from the `sods-shaded` module and compared.
- Native libraries: POI, SODS and their dependencies are pure Java without native libraries; the only native library in the APK comes from Jetpack Compose.
- ODS encryption: reads the three kinds of encryption LibreOffice writes (AES-256-CBC or Blowfish with PBKDF2, and whole-package AES-256-GCM with Argon2id) and writes AES-256-CBC with PBKDF2; when the device lacks an algorithm, it reports `UNSUPPORTED` with the name of the algorithm.
- Package size: R8 keeps only the POI classes and OOXML schemas that spreadsheets use, and POI adds about 2.7 MB to the release APK (measurements are recorded in appendix F of the roadmap).
- Logs and temporary files: only POI log messages at warn level and above go to the Android log; temporary files of streaming writes stay in the cache directory of the plugin and are deleted when the write finishes.

******

### Plugin interface

******

The following information targets AutoJs6 host and plugin developers; the host uses these identifiers to discover the plugin and negotiate capabilities:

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

### Roadmap

******

Plans, design decisions and progress are recorded as a checklist in ROADMAP.md. Unchecked items were not implemented.

- [View ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### Release history

******

#### v1.1.2

_2026/12/05_

- `Fix` When the plugin follows AutoJs6 and AutoJs6's night mode is set to follow the system, the first cold start after the system switched between light and dark still drew the splash screen in the previous night mode and then jumped to the right appearance. The splash screen now changes with the system (Android 12 and later)
- `Improvement` Updated the links to autojs6.com to their GitHub addresses (the domain expires in March 2027)

#### v1.1.1

_2026/12/01_

- `Fix` When the plugin appearance differs from the system (for example a light system with the plugin following a dark AutoJs6), the splash screen of a cold start was drawn in the system's night mode and then jumped to the plugin's. The plugin now tells the system its appearance, so on Android 12 and later, from the second start after installation, the splash screen uses it right away (on Android 11 and earlier the splash screen still follows the system)

#### v1.1.0

_2026/11/22_

- `Hint` Script features added in 1.1.0 (ods files, template filling, rendering sheets to images and charts) require AutoJs6 6.8.1 (internal build 6642) or later; when a newer AutoJs6 is paired with version 1.0.0 of this plugin, these methods report UNSUPPORTED and prompt to update the plugin
- `Hint` ods and xlsx features do not fully match: custom number formats, hyperlinks, data validation and other content are lost when saved to ods (the full list is in the "Supported formats" section of the README); before the editor overwrites an ods file for the first time, it lists this content; to keep it, save as xlsx instead
- `Hint` Script usage of the new features: the [xlsx module in the AutoJs6 documentation](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `Feature` ods files (the format used by LibreOffice and other office suites): scripts, the viewer and the editor can all open and save them, including encrypted files (the encryption methods of all LibreOffice versions) and the charts in them; larger ods files are read as streams automatically and shown page by page in the viewer; xlsx, xls, csv and other formats can be converted to and from ods
- `Feature` Charts: scripts can add, read, modify and delete charts in xlsx, xlsm and ods files, in 8 types (column and bar, line, pie, doughnut, area, scatter, radar and bubble; column and bar charts can be stacked or 100% stacked), and series can reference other sheets; the streaming writer can add charts too; charts are converted along with the rest when converting between xlsx and ods
- `Feature` The viewer shows the pictures and charts in sheets (charts are drawn from the data in the file, 3-D charts are drawn in 2-D, and unsupported types are drawn as placeholder boxes); long-press a picture to "Save picture"
- `Feature` Editor: select a range and "Insert chart" (8 types, with a preview in the dialog), and select a chart to edit or delete it, all with undo and redo; xls and csv files do not support charts
- `Feature` Template filling (xlsx.fill): mark the places to fill in an xlsx, xlsm, xls or ods template with placeholders enclosed in `{{` and `}}`, pass the data, and a report is generated; supports copying rows per array item (formulas in the block expand with them), nested loops, copying column groups sideways to build cross tables, keeping or deleting content by condition, generating one sheet per item, and image placeholders; a missing value can be left empty, keep its placeholder or raise an error
- `Feature` Rendering sheets to images (xlsx.renderImage and sheet.renderImage): draws sheets in a file (optionally a given range), row arrays in a script, or a workbook that is open but not yet saved as png, jpg or webp images, with styles, merged cells, pictures and charts drawn as the viewer shows them; a sheet that is too large can be split into pages automatically by row count or height and output as several images; without an output path, an Image object is returned for the images module to process
- `Feature` Node.js (Node.js Runtime 2.2.0 and later) and Bun (Bun Runtime 0.23.0 and later) scripts can use these new methods too, all returning Promises
- `Feature` New "Export as image" in the viewer's side menu: draws the used range or the selection of the current sheet as an image, with a choice of scale, row and column headings and format, and saves it to Documents/3-Tally Sheet/ or shares it; beyond the image size limit, it can switch to pages
- `Feature` Two new toolbox wizards, "Fill a template" and "Convert to image": the first picks a template and a JSON data file to generate a report, with a choice of how missing values are handled; the second draws a sheet or a range of it as png, jpg or webp images, optionally split into pages, with a preview on the result page
- `Feature` The spreadsheet tools of the AutoJs6 file manager add "Convert to ods" and "Convert to image" (draws the used range at a scale of 2, split by rows when it does not fit in one image); the existing conversion, merge and split tools accept ods files too, and the toolbox wizards can also output ods
- `Feature` The seven toolbox wizards, "Export as image" in the viewer and the "Insert chart" dialog of the editor offer "Script code": the xlsx call that does the same, which can be copied or opened with "New script in AutoJs6"
- `Feature` The viewer opens a spreadsheet ready to edit, without tapping "Edit" first; the top-right menu adds "Read-only mode", which locks the content while still allowing range selection, copying, search, freeze panes and export as image, and keeps unsaved changes; files that cannot be edited (over 20 MiB or 1,000,000 cells, tables shown by scripts and so on) open read-only and say why, and a csv is also loaded whole and ready to edit as far as memory allows, showing the progress while a large one loads, which Back cancels, and opens read-only with the reason beyond that; with all files access, a spreadsheet opened from the system "Files" app can also be saved in place instead of only with Save as
- `Feature` A side menu at the top left of the viewer: Save as, Export as image, Open a spreadsheet, recent files (the latest 5 listed directly, plus the full list where each can be removed or all cleared), Home, Settings and Exit; files opened in the viewer are recorded in the recent files too, and switching files asks first when there are unsaved changes
- `Fix` Formulas of conditional formatting and data validation in xls files were shifted: rules written by this plugin applied to other cells in Excel (for example MOD(B2,2)=0 set on B2:B11 became MOD(C3,2)=0 in Excel), and reading an xls saved by Excel turned formulas with relative references into unreadable text; formulas are now written and read as Excel does. An xls written by 1.0.0 reads back with the formulas Excel actually applies; set those rules again if needed
- `Fix` After inserting or deleting columns in an xls file and then writing cells, moved cells could be lost on saving (for example, filling a newly inserted column could overwrite the cells shifted to its right), and a moved cell whose type changed (for example from a number to text) still read back with its old value; both the column insert / delete of scripts and the viewer's editor were affected
- `Fix` Functions added in Excel 2007 or later, such as IFERROR, SUMIFS, COUNTIFS, IFS and CONCAT, showed #NAME? in Excel and #ADDIN? in LibreOffice when used in xls files; they are now written the way Excel writes them, and existing xls files (including those written by 1.0.0) are fixed when saved again. In xlsx files, newer functions such as STDEV.S, IFS and CONCAT lacked the prefix Excel requires, so Excel asked to repair the file; this is fixed as well. Formulas read back show these function names with the _xlfn. prefix, as in files saved by Excel
- `Fix` After clearRules cleared the top-left part of the area of a conditional format or data validation in an xlsx file, the rule on the remaining area checked other cells (for example, after clearing A1:A3 from A1>0 on A1:A10, A4 checked A1); the viewer also judged some areas of an xlsx conditional format applied to several areas against the wrong cells
- `Fix` Formulas of conditional formatting and data validation in xls files were still shifted in several places: data validation copied when saving as another format, converting, merging or splitting files; the data validation the viewer's editor checks input against (the same for xlsx data validation applied to several areas); and, after inserting or deleting rows or columns, area references and references to other sheets in conditional formatting (which were shifted or became #REF!). All of these are now fixed
- `Fix` In xls files saved by Excel, the fill color of conditional formatting could not be read and was not shown in the viewer (Excel records the fill color differently from this plugin)
- `Fix` After inserting or deleting rows or columns, data validation in xls files stayed on its old cells instead of moving along; in xlsx files the formulas of data validation did not move, and conditional formatting on other sheets that points at the sheet was not updated. Conditional formatting and data validation in both formats now move their areas and formulas the way Excel does
- `Fix` When columns are inserted in the sheet of a conditional formatting or data validation rule, relative references to other sheets in the rule now move right along with the rule, as in Excel (for example D6>Other!B6 on D6:D8 becomes E6>Other!C6 on E6:E8); when rows are inserted or deleted, or columns deleted, such references keep pointing at the same cells
- `Fix` Functions added in Excel 2007 or later, such as IFERROR, SUMIFS and STDEV.S, could not be computed by Excel when used in conditional formatting, data validation or defined names of xls files, so those rules had no effect; they are now written the way Excel writes them, and existing xls files are fixed when saved again. In the conditional formatting and data validation of xlsx files, newer functions such as STDEV.S lacked the prefix Excel requires, so Excel asked to repair the file; the prefix is now added
- `Fix` Text in xlsx files written by createWriter (and in files from some other programs) could not be changed: after xlsx.open, set and save, the old text read back, template filling did not replace the placeholders in it, and saving changes made in the viewer's editor kept the old text too; it can now be changed normally
- `Fix` Excel keeps conditional formatting and data validation whose formulas point at other sheets in a separate extension part of xlsx files, and the plugin did not see these rules: getRules did not return them, the viewer did not show their formats, the editor neither checked input against them nor offered their drop-down lists, they did not move when rows or columns were inserted or deleted, clearRules could not clear them, converting, merging and splitting files did not copy them, and saving as ods did not list them among the content that is lost. They are now handled like other rules and still saved the way Excel saves them
- `Fix` ods files without a style section (such as minimal ods files written by hand or by some tools) were read as having 0 sheets and treated as empty; they are now read normally. ods files saved by LibreOffice and Excel were not affected
- `Fix` After a sheet was renamed or deleted, conditional formatting and data validation on other sheets that point at it were not updated: after a rename they still used the old name, after a deletion they still pointed at a sheet that no longer exists; on a rename, charts on other sheets and names that apply only within another sheet were not updated either, and when the new name contains characters such as spaces, the references in the sheet's own charts were written wrongly. As in Excel, a rename now writes the new name (quoted where needed) and a deletion turns the references into #REF! (charts included); scripts, the editor and template filling all work this way
- `Fix` When the language, night mode or theme color of AutoJs6 differed from the system settings, the plugin's screens reloaded once right after opening (a brief flash; a viewer opened by xlsx.view in a script reported itself as not visible for that moment, so replacing it with another xlsx.view call right then failed); they now open directly with the AutoJs6 appearance read last
- `Improvement` The release history page now expands and collapses by version: a collapsed version shows its date and the number of entries per category, an expanded one names each category once; all versions can be expanded or collapsed at once, and the newest one opens expanded; the page is titled "Release history" (formerly "Version history") with the plugin name as the subtitle, and its entries in the "About" section of the settings and in the update dialog are renamed to match
- `Improvement` Links on the release history page now show as link text that opens in the browser when tapped, instead of their raw markup
- `Improvement` When the GB18030 encoding is chosen in format conversion or csv re-encoding of the toolbox, or in the file manager, a one-time notice explains that newer versions of Excel show garbled text when opening a csv without a BOM, and how to open it correctly in Excel
- `Improvement` The editor's "Saved with notes" message and the notes listed on the toolbox result page, after "Export as image" in the viewer and on the file manager tool page are now shown in the interface language instead of the original English; scripts still get the warnings in English
- `Dependency` Attach SODS 1.10.1 (the ods engine; the StAX API it needs is relocated and shared with Apache POI)

##### For more release history, refer to

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-en.md)

******

### Build

******

This section targets developers who want to build the plugin from source.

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

### License

******

The project code is licensed under the [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE). Third-party components and data are listed in the third-party notices.

- [Third-party notices (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### Related links

******

- AutoJs6 project: https://github.com/SuperMonster003/AutoJs6
