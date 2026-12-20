package com.burp.sensitive.ui;

import com.autojs.strike.model.Finding;
import com.autojs.strike.report.ReportExporter;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.net.URI;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

/**
 * Burp 结果面板:去重 JTable + 类型过滤 + 搜索 + 清空 + 导出。
 */
public class ResultsPanel extends JPanel {
    private final FindingsTableModel model = new FindingsTableModel();
    private final JTable table = new JTable(model);
    private final JComboBox<String> filterCombo = new JComboBox<>(new String[]{"全部"});
    private final JLabel countLabel = new JLabel("发现 0 条");
    private final JTextField searchField = new JTextField(16);
    private Runnable onClear = () -> {};

    public ResultsPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        // 顶部作者信息栏(作者 + 可点击 GitHub 链接)
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 30, 30));
        JLabel author = new JLabel("Author: NANA");
        author.setForeground(Color.WHITE);
        author.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
        author.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 4));
        header.add(author, BorderLayout.WEST);
        JLabel github = new JLabel("GitHub: https://github.com/C4nXu3");
        github.setForeground(new Color(100, 180, 255));
        github.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        github.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        github.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 8));
        github.setToolTipText("点击打开 GitHub");
        github.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                openBrowser("https://github.com/C4nXu3");
            }
        });
        header.add(github, BorderLayout.EAST);

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        toolbar.add(new JLabel("类型:"));
        toolbar.add(filterCombo);
        toolbar.add(new JLabel("搜索:"));
        toolbar.add(searchField);
        JButton filterBtn = new JButton("过滤");
        JButton resetBtn = new JButton("重置");
        JButton clearBtn = new JButton("清空");
        JButton exportBtn = new JButton("导出报告");
        toolbar.add(filterBtn);
        toolbar.add(resetBtn);
        toolbar.add(clearBtn);
        toolbar.add(exportBtn);
        toolbar.add(countLabel);

        // 自定义排序:严重等级列按等级(critical>high>medium>low)而非首字符
        TableRowSorter<FindingsTableModel> sorter = new TableRowSorter<>(model);
        sorter.setComparator(1, (Comparator<Object>) (a, b) -> {
            String sa = a == null ? "" : a.toString();
            String sb = b == null ? "" : b.toString();
            return Integer.compare(severityRank(sa), severityRank(sb));
        });
        table.setRowSorter(sorter);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        table.getColumnModel().getColumn(0).setPreferredWidth(140);
        table.getColumnModel().getColumn(1).setPreferredWidth(70);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(380);
        table.getColumnModel().getColumn(4).setPreferredWidth(320);
        table.getColumnModel().getColumn(5).setPreferredWidth(60);
        table.getColumnModel().getColumn(6).setPreferredWidth(70);
        table.setRowHeight(22);

        DefaultTableCellRenderer trunc = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel,
                                                           boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, v, sel, focus, row, col);
                if (v instanceof String && ((String) v).length() > 60) {
                    setToolTipText((String) v);
                    setText(((String) v).substring(0, 60) + "...");
                }
                return c;
            }
        };
        table.getColumnModel().getColumn(3).setCellRenderer(trunc);
        table.getColumnModel().getColumn(4).setCellRenderer(trunc);

        // 严重等级列着色:critical 深红 / high 红 / medium 黄 / low 不上色
        table.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel,
                                                           boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, v, sel, focus, row, col);
                String sev = v == null ? "" : v.toString();
                if (sel) {
                    // 选中行保持系统高亮,但文字按等级着色
                    if ("critical".equalsIgnoreCase(sev)) c.setForeground(new Color(120, 0, 0));
                    else if ("high".equalsIgnoreCase(sev)) c.setForeground(new Color(180, 0, 0));
                    else if ("medium".equalsIgnoreCase(sev)) c.setForeground(new Color(140, 120, 0));
                    else c.setForeground(t.getForeground());
                } else {
                    if ("critical".equalsIgnoreCase(sev)) {
                        c.setBackground(new Color(139, 0, 0));       // 深红
                        c.setForeground(Color.WHITE);
                    } else if ("high".equalsIgnoreCase(sev)) {
                        c.setBackground(new Color(220, 20, 20));     // 红
                        c.setForeground(Color.WHITE);
                    } else if ("medium".equalsIgnoreCase(sev)) {
                        c.setBackground(new Color(255, 215, 0));     // 黄
                        c.setForeground(Color.BLACK);
                    } else {
                        c.setBackground(t.getBackground());          // low 不上色
                        c.setForeground(t.getForeground());
                    }
                }
                return c;
            }
        });

        JPanel north = new JPanel(new BorderLayout());
        north.add(header, BorderLayout.NORTH);
        north.add(toolbar, BorderLayout.SOUTH);
        add(north, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        filterCombo.addActionListener(e -> {
            model.setTypeFilter((String) filterCombo.getSelectedItem());
            updateCount();
        });
        filterBtn.addActionListener(e -> applyFilter());
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            model.setKeyword(null);
            model.setTypeFilter((String) filterCombo.getSelectedItem());
            updateCount();
        });
        clearBtn.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "确认清空全部发现?", "清空",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                clearAll();
            }
        });
        exportBtn.addActionListener(e -> exportReport());

        // 值列右键复制 + 来源列点击跳转
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                maybeShowCopyMenu(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                maybeShowCopyMenu(e);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                maybeJumpSource(e);
            }
        });
    }

    /** 值列(第4列)右键弹复制菜单;来源列(第5列)单击跳转 */
    private void maybeShowCopyMenu(MouseEvent e) {
        if (!SwingUtilities.isRightMouseButton(e)) return;
        int row = table.rowAtPoint(e.getPoint());
        int col = table.columnAtPoint(e.getPoint());
        if (row < 0 || col != 3) return; // 仅值列
        Object val = table.getValueAt(row, col);
        if (val == null) return;
        JPopupMenu menu = new JPopupMenu();
        JMenuItem copy = new JMenuItem("复制");
        String text = val.toString();
        copy.addActionListener(ev -> copyToClipboard(text));
        menu.add(copy);
        menu.show(table, e.getX(), e.getY());
    }

    /** 来源列(第5列)单击跳转到该 URL */
    private void maybeJumpSource(MouseEvent e) {
        if (!SwingUtilities.isLeftMouseButton(e)) return;
        if (e.getClickCount() != 1) return;
        int row = table.rowAtPoint(e.getPoint());
        int col = table.columnAtPoint(e.getPoint());
        if (row < 0 || col != 4) return; // 仅来源列
        Object src = table.getValueAt(row, col);
        if (src != null) {
            String url = src.toString().trim();
            if (!url.isEmpty()) openBrowser(url);
        }
    }

    /** 严重等级 → 排序权重(越小越靠前):critical<high<medium<low */
    private int severityRank(String s) {
        if (s == null) return 9;
        switch (s.toLowerCase()) {
            case "critical": return 0;
            case "high": return 1;
            case "medium": return 2;
            case "low": return 3;
            default: return 9;
        }
    }

    /** 打开浏览器(URL 兼容 http/https;来源列可能是 ws:// 等则补 https) */
    private void openBrowser(String url) {
        try {
            String target = url;
            if (!target.startsWith("http://") && !target.startsWith("https://")) {
                target = "https://" + target;
            }
            Desktop.getDesktop().browse(new URI(target));
        } catch (Exception ex) {
            // 无法打开时忽略
        }
    }

    /** 复制文本到系统剪贴板 */
    private void copyToClipboard(String text) {
        try {
            Toolkit.getDefaultToolkit().getSystemClipboard()
                    .setContents(new StringSelection(text), null);
        } catch (Exception ex) {
            // 忽略
        }
    }

    public void setOnClear(Runnable r) {
        this.onClear = r;
    }

    /** 扫描线程经 invokeLater 切到 EDT 后调用 */
    public void onFindings(List<Finding> findings) {
        model.addAll(findings);
        refreshFilterCombo();
        updateCount();
    }

    /** 清空表格(由 clear 按钮 + ScanCoordinator.clear 联动) */
    public void clearTable() {
        model.clear();
        updateCount();
    }

    private void applyFilter() {
        model.setTypeFilter((String) filterCombo.getSelectedItem());
        model.setKeyword(searchField.getText());
        updateCount();
    }

    private void refreshFilterCombo() {
        String sel = (String) filterCombo.getSelectedItem();
        filterCombo.removeAllItems();
        filterCombo.addItem("全部");
        for (String t : model.availableTypes()) filterCombo.addItem(t);
        if (sel != null) filterCombo.setSelectedItem(sel);
    }

    private void updateCount() {
        countLabel.setText("显示 " + table.getRowCount() + " 条 / 发现 " + model.getRowCount() + " 条");
    }

    private void clearAll() {
        model.clear();
        onClear.run();
        updateCount();
    }

    private void exportReport() {
        List<Finding> findings = model.snapshot();
        if (findings.isEmpty()) {
            JOptionPane.showMessageDialog(this, "暂无发现可导出");
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("导出报告");
        chooser.setSelectedFile(new File("AutoJSstrike_burp_report.md"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File file = chooser.getSelectedFile();
        Path path = file.toPath();
        try {
            String name = file.getName().toLowerCase();
            if (name.endsWith(".csv")) {
                ReportExporter.exportCsv(path, findings);
            } else {
                if (!name.endsWith(".md")) path = file.toPath().resolveSibling(file.getName() + ".md");
                ReportExporter.exportMarkdown(path, findings);
            }
            JOptionPane.showMessageDialog(this, "报告已导出:\n" + path.toAbsolutePath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "导出失败: " + ex.getMessage());
        }
    }
}
