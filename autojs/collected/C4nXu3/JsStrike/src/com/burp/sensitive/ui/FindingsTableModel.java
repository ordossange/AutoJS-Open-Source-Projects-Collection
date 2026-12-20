package com.burp.sensitive.ui;

import com.autojs.strike.model.Finding;

import javax.swing.table.AbstractTableModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * 去重表格模型:LinkedHashMap 按签名去重保序,5000 行上限淘汰最旧。
 * rows 视图缓存(O(1) getValueAt),支持类型 + 关键词过滤。
 * 只在 EDT 修改(所有入口经 invokeLater),内部无需加锁。
 */
public class FindingsTableModel extends AbstractTableModel {
    public static final int MAX_ROWS = 5000;
    private static final String[] COLUMNS = {"敏感类型", "严重等级", "键", "值", "来源", "范围", "时间"};

    private final LinkedHashMap<String, Finding> map = new LinkedHashMap<>();
    private final SimpleDateFormat fmt = new SimpleDateFormat("HH:mm:ss");

    private String typeFilter = null;
    private String keyword = null;
    private List<Finding> rows = new ArrayList<>();

    @Override
    public int getRowCount() {
        return rows.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.length;
    }

    @Override
    public String getColumnName(int c) {
        return COLUMNS[c];
    }

    @Override
    public Object getValueAt(int row, int col) {
        if (row >= rows.size()) return "";
        Finding f = rows.get(row);
        switch (col) {
            case 0: return f.type;
            case 1: return f.severity;
            case 2: return f.key;
            case 3: return f.value;
            case 4: return f.source;
            case 5: return f.scope;
            case 6: return fmt.format(new Date(f.firstSeenAt));
            default: return "";
        }
    }

    /** EDT 调用:去重 + 淘汰最旧 + 重建可见行 */
    public void addAll(List<Finding> findings) {
        if (findings == null || findings.isEmpty()) return;
        boolean changed = false;
        for (Finding f : findings) {
            if (map.containsKey(f.signature())) continue;
            map.put(f.signature(), f);
            changed = true;
        }
        if (!changed) return;
        while (map.size() > MAX_ROWS) {
            var it = map.keySet().iterator();
            if (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
        rebuild();
        fireTableDataChanged();
    }

    public void clear() {
        if (map.isEmpty()) return;
        map.clear();
        rows.clear();
        fireTableDataChanged();
    }

    public void setTypeFilter(String f) {
        typeFilter = (f == null || f.isEmpty() || "全部".equals(f)) ? null : f;
        rebuild();
        fireTableDataChanged();
    }

    public void setKeyword(String kw) {
        keyword = (kw == null || kw.trim().isEmpty()) ? null : kw.trim().toLowerCase(Locale.ROOT);
        rebuild();
        fireTableDataChanged();
    }

    private void rebuild() {
        List<Finding> out = new ArrayList<>(map.size());
        for (Finding f : map.values()) {
            if (typeFilter != null && !typeFilter.equals(f.type)) continue;
            if (keyword != null && !matches(f)) continue;
            out.add(f);
        }
        rows = out;
    }

    private boolean matches(Finding f) {
        return contains(f.type) || contains(f.key) || contains(f.value) || contains(f.source);
    }

    private boolean contains(String s) {
        return s != null && s.toLowerCase(Locale.ROOT).contains(keyword);
    }

    public String[] availableTypes() {
        return map.values().stream().map(f -> f.type).distinct().sorted().toArray(String[]::new);
    }

    public List<Finding> snapshot() {
        return new ArrayList<>(map.values());
    }
}
