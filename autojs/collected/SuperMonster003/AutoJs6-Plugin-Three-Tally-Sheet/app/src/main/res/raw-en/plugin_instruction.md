3-Tally Sheet is the spreadsheet plugin of AutoJs6: scripts can read and write XLSX / XLSM, XLS, CSV / TSV and ODS files, including styles, formulas, charts and encrypted workbooks, and can also generate reports from templates or render spreadsheets as images. It is also a spreadsheet tool that works without AutoJs6, with a built-in viewer, an editor and tools such as format conversion.

### Getting started

1. Open 3-Tally Sheet from the launcher, and on the "File access" card of the home page tap "Grant access" so the plugin can read and write the files you choose.
2. Tap "Open a spreadsheet", pick a file, browse and change it in the viewer, then tap "Save"; to only look, check "Read-only mode" in the top-right menu.
3. Enable this plugin in the "Plugin center" of AutoJs6.
4. Call the `xlsx` module in scripts to read and write spreadsheets; see the examples below.

### Main features

- **Viewer**: shows styles, conditional formatting, hyperlinks, comments, pictures and charts, with a frozen header row and first column; switches between sheets, sorts and offers "Search", and opens encrypted workbooks and ODS files; long-press a picture to "Save picture", "Export as image" in the side menu at the top left saves or shares the used range or the selection as an image, and "Read-only mode" in the top-right menu keeps the spreadsheet view-only while still allowing range selection and copying.
- **Editor**: files open ready to edit values and formulas, rows, columns and sheets, styles, column widths and row heights; copies and pastes cells with their styles (formulas follow the new position), offers "Insert chart" for a selected range, with "Undo" and "Redo"; with unsaved changes, going back or exiting asks whether to save them first.
- **ODS**: opens and saves the ODS files used by LibreOffice and other software; content that ODS cannot store (such as hyperlinks and data validation) is listed before a file is overwritten for the first time, and the default button is "Save as".
- **Toolbox**: "Convert format", "Merge files", "Split a file", "Change csv encoding", "Remove duplicate rows", "Fill a template" and "Convert to image" run in the background with progress in a notification, and "Tasks" on the home page lists them; "Script code" on the confirmation and result pages gives the `xlsx` call that does the same, which can be copied or opened with "New script in AutoJs6".
- **Encryption**: the viewer and the toolbox open password-protected XLSX and XLS files; when the toolbox writes a result, it can keep the original password, set a new one or use none.
- **CSV**: detects the encoding (including GBK and UTF-16) and the delimiter, and falls back to "Default encoding for reading"; writes UTF-8 with a BOM by default, so Excel shows no garbled text.
- **File manager entries**: the AutoJs6 file manager opens spreadsheets with this plugin directly, and runs format conversion (including "Convert to ods" and "Convert to image"), merging, splitting and csv re-encoding on the selected files.
- **Settings**: the "Output folder" of the toolbox (Documents/3-Tally Sheet by default), the default csv encodings for reading and writing, "Byte order mark (BOM)" and "Check for updates".
- **Appearance**: "Language", "Night mode" and "Theme color" follow AutoJs6 by default and can be set separately; the "Launcher icon" can be switched too.

### Using it in scripts

In the Rhino scripts of AutoJs6, read and write spreadsheets through the global module `xlsx` (alias `$xlsx`). The example below writes report.xlsx with formulas and a frozen header row in the working directory of the script, then reads it back keyed by the header:

```js
xlsx.write('./report.xlsx', [
    ['Item', 'Qty', 'Price', 'Total'],
    ['Pen', 3, 1.5, { f: 'B2*C2' }],
    ['Book', 2, 12, { f: 'B3*C3' }],
], { header: true, columnWidths: 'auto', freeze: { rows: 1 } });
let items = xlsx.read('./report.xlsx', { header: true });
toastLog(items[1].Item + ': ' + items[1].Total);
```

The example below opens report.xlsx in the viewer; when the user taps a row, it shows the values of that row and closes the viewer. AutoJs6 must be in the foreground to open the viewer:

```js
let session = xlsx.view('./report.xlsx', { selectable: true });
session.on('select', (e) => {
    toastLog(e.values.join(', '));
    session.close({ finish: true });
});
```

- Shortcut methods such as `read` and `write` open and close the file on every call; for several steps on one file, open the workbook with `xlsx.open` and call `close()` when done.
- Synchronous methods block the current thread; in the interface callbacks of ui scripts use the matching `Async` method instead, which returns a Promise, reports progress through `onProgress` and can be cancelled.
- In Node.js, load it with `require('autojs6:xlsx')`; in Bun, use `host.xlsx`. The methods are the same and all return Promises.
- See [AutoJs6 documentation > Xlsx](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx) for the full usage and the error codes.

### Requirements

- Android 7.0 or later. The viewer, the editor and the toolbox do not need AutoJs6.
- The `xlsx` module and the file manager entries need AutoJs6 6.8.1 or later, with this plugin enabled in the "Plugin center".
- Apps packaged by AutoJs6 can also use the `xlsx` module: they must be packaged by AutoJs6 6.8.1 or later, and this plugin must be installed on the device that runs them.
- Node.js scripts require Node.js Runtime 2.2.0 or later and must declare `files` and the other needed capabilities in `node.permissions` of `project.json`.
- Bun scripts require Bun Runtime 0.23.0 or later (Android 13 and later), with `xlsx.control` turned on in its settings.
- The "All files access" permission is only used to open and save files in the plugin's own screens, and files used by scripts do not need it; the notification permission (Android 13 and later) shows the progress of toolbox tasks.

### FAQ

**How large spreadsheets are opened**

Workbooks of up to 1 million cells are loaded whole; larger ones are read as a stream automatically, with memory use independent of the size, and the viewer then shows values without styles. Scripts process large sheets in batches with `sheet.eachRow` and write them row by row with `xlsx.createWriter`.

**Why a result of a file manager tool is marked "Copy"**

Without the "All files access" permission, the plugin cannot open the result file directly, so it opens a copy. The copy can be changed right away, but changes can only be kept with "Save as" in a new file; once the permission is granted in the plugin, results open directly.

**How macros (VBA) are handled**

The plugin neither runs nor edits macros. XLSM files can be read and keep their macros unchanged when saved.

Compatibility, permissions and security are described on the [project page](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet).
