package com.github.miachm.sods;

/**
 * Replacement of the SODS 1.10.1 class of the same name (roadmap D244, Q146 (a)).
 * <p>
 * The original parser took the first {@code config:config-item-map-indexed} under {@code office:settings} as the views
 * and the first {@code config:config-item-map-named} of the first view as the tables, without looking at their names.
 * This version looks for {@code ooo:view-settings}, {@code Views} and {@code Tables} by {@code config:name}; the
 * replaced {@link OdsReader} parses {@code settings.xml} after {@code content.xml}, so the sheets exist when their
 * freeze panes are applied. Everything else is unchanged. Classes of the sods-shaded project precede the SODS jar in
 * the shaded jar, so this class replaces the original one.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D244, Q146 (a)). 原解析器不看名字, 把 {@code office:settings} 下第一个
 * {@code config:config-item-map-indexed} 当作视图表, 把第一个视图里第一个 {@code config:config-item-map-named} 当作工作表表.
 * 本版本按 {@code config:name} 查找 {@code ooo:view-settings}, {@code Views} 与 {@code Tables}; 替换后的 {@link OdsReader}
 * 在 {@code content.xml} 之后才解析 {@code settings.xml}, 应用冻结窗格时工作表已经存在. 其余不变.
 * sods-shaded 工程自身的类在合并 jar 中先于 SODS jar, 因此本类取代原类.
 */
class SettingsParser {
    private final SpreadSheet spread;

    SettingsParser(SpreadSheet spread) {
        this.spread = spread;
    }

    void parseSettings(XmlReaderInstance root) {
        XmlReaderInstance settingsEl = root.nextElement("office:settings");
        if (settingsEl == null) return;

        // ooo:view-settings > Views > first view > Tables, each found by its config:name, so that a file
        // without Views (LibreOffice headless, Excel) does not pick another map of the same kind.
        XmlReaderInstance viewSettings = named(settingsEl, "config:config-item-set", "ooo:view-settings");
        if (viewSettings == null) return;

        XmlReaderInstance viewsMap = named(viewSettings, "config:config-item-map-indexed", "Views");
        if (viewsMap == null) return;

        // Only the first view entry matters
        XmlReaderInstance viewEntry = viewsMap.nextElement("config:config-item-map-entry");
        if (viewEntry == null) return;

        XmlReaderInstance tablesMap = named(viewEntry, "config:config-item-map-named", "Tables");
        if (tablesMap == null) return;

        while (tablesMap.hasNext()) {
            XmlReaderInstance sheetEntry = tablesMap.nextElement("config:config-item-map-entry");
            if (sheetEntry == null) break;

            String sheetName = sheetEntry.getAttribValue("config:name");
            if (sheetName == null) continue;

            Sheet sheet = findSheet(sheetName);
            if (sheet == null) continue;

            parseSheetSettings(sheetEntry, sheet);
        }
    }

    private static XmlReaderInstance named(XmlReaderInstance parent, String tag, String name) {
        while (parent.hasNext()) {
            XmlReaderInstance child = parent.nextElement(tag);
            if (child == null) return null;
            if (name.equals(child.getAttribValue("config:name"))) return child;
        }
        return null;
    }

    private void parseSheetSettings(XmlReaderInstance sheetEntry, Sheet sheet) {
        int hSplitMode = 0, vSplitMode = 0;
        int hSplitPos = 0, vSplitPos = 0;

        while (sheetEntry.hasNext()) {
            XmlReaderInstance item = sheetEntry.nextElement("config:config-item");
            if (item == null) break;

            String name = item.getAttribValue("config:name");
            XmlReaderInstance chars = item.nextElement(XmlReaderInstance.CHARACTERS);
            if (name == null || chars == null) continue;

            String value = chars.getContent();
            if (value == null) continue;

            try {
                int v = Integer.parseInt(value.trim());
                switch (name) {
                    case "HorizontalSplitMode":     hSplitMode = v; break;
                    case "VerticalSplitMode":       vSplitMode = v; break;
                    case "HorizontalSplitPosition": hSplitPos  = v; break;
                    case "VerticalSplitPosition":   vSplitPos  = v; break;
                }
            } catch (NumberFormatException ignored) {}
        }

        // Split mode 2 = freeze; only apply if position is non-zero
        if (hSplitMode == 2 && hSplitPos > 0) sheet.freezeColumns(hSplitPos);
        if (vSplitMode == 2 && vSplitPos > 0) sheet.freezeRows(vSplitPos);
    }

    private Sheet findSheet(String name) {
        for (int i = 0; i < spread.getNumSheets(); i++) {
            Sheet s = spread.getSheet(i);
            if (name.equals(s.getName())) return s;
        }
        return null;
    }
}
