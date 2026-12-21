<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="{{ repo_url }}/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="{{ repo_url }}/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="{{ icon_alt }}" border="0" width="128" />
    </picture>
  </p>

  <p>{{ text_plugin_synopsis }}</p>

  <p>
    <a href="{{ repo_url }}/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/{{ repo_slug }}?label=Release"/></a>
    <a href="{{ repo_url }}/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/{{ repo_slug }}?color=A24232&label=Issues"/></a>
    <a href="{{ license_url }}"><img alt="GitHub License" src="https://img.shields.io/github/license/{{ repo_slug }}?color=534BAE&label=License"/></a>
  </p>
</div>

******

### {{ h3_languages_with_ascii }}

******

{{ p_languages_all_supported_for_readme }}:

{{ placeholder_ul_languages_all_supported }}

******

### {{ h3_introduction }}

******

{{ p_introduction_what }}

{{ p_introduction_how }}

> {{ p_status_note }}

******

### {{ h3_features }}

******

{{ placeholder_features }}

#### {{ h4_formats }}

{{ p_formats_intro }}:

{{ formats_table }}

{{ p_formats_ods_note }}

******

### {{ h3_usage }}

******

{{ placeholder_usage_steps }}

> {{ p_usage_note }}

******

### {{ h3_compatibility }}

******

{{ placeholder_compatibility_points }}

******

### {{ h3_script_api }}

******

{{ p_script_api_intro }}:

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

{{ placeholder_api_points }}

******

### {{ h3_faq }}

******

{{ placeholder_faq }}

******

### {{ h3_security }}

******

{{ p_security_intro }}

{{ placeholder_security_points }}

******

### {{ h3_engine }}

******

{{ p_engine_intro }}

{{ placeholder_engine_points }}

******

### {{ h3_plugin_interface }}

******

{{ p_plugin_interface }}:

```text
application id: {{ plugin_application_id }}
plugin id: {{ plugin_id }}
engine: {{ plugin_engine }}
variant: {{ plugin_variant }}
info service: {{ info_action }} (category {{ info_category }})
capability service: {{ discovery_action }} (category {{ discovery_category }})
viewer activity: {{ viewer_action }}, android.intent.action.VIEW (csv, tsv, xls, xlsx, xlsm, ods)
wake action: {{ wake_action }}
minimum host build: {{ required_host_version_code }}
spreadsheet engine: Apache POI {{ poi_version }}, javax.xml.stream relocated to io.github.supermonster003.shaded.javax.xml.stream
ods engine: SODS {{ sods_version }}, its StAX references relocated to the same package
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### {{ h3_roadmap }}

******

{{ p_roadmap }}

- [{{ text_link_roadmap }}]({{ roadmap_url }})

******

### {{ h3_release_history }}

******

{{ placeholder_latest_release_history }}

##### {{ h5_for_more_release_history }}

* {{ placeholder_read_more_in_changelog_md }}

******

### {{ h3_build }}

******

{{ p_build_intro }}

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

### {{ h3_license }}

******

{{ p_license }}

- [{{ text_link_third_party }}]({{ third_party_url }})

******

### {{ h3_links }}

******

- {{ text_link_autojs6 }}: {{ autojs6_url }}
