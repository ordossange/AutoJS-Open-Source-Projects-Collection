package com.autojs.strike.report;

import com.autojs.strike.model.Finding;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 导出已发现的敏感信息为 Markdown / CSV。
 */
public final class ReportExporter {
    private ReportExporter() {
    }

    private static String ts(long millis) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(millis));
    }

    /** 导出 Markdown 报告 */
    public static void exportMarkdown(Path file, List<Finding> findings) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            w.write("# AutoJSstrike 敏感信息发现报告\n\n");
            w.write("导出时间: " + ts(System.currentTimeMillis()) + "\n");
            w.write("发现总数: " + findings.size() + "\n\n");

            // 按严重等级统计
            long high = findings.stream().filter(f -> "high".equals(f.severity) || "critical".equals(f.severity)).count();
            long medium = findings.stream().filter(f -> "medium".equals(f.severity)).count();
            long low = findings.stream().filter(f -> "low".equals(f.severity)).count();
            w.write("高危/严重: " + high + " | 中危: " + medium + " | 低危: " + low + "\n\n");

            w.write("| # | 类型 | 键 | 值 | 来源 | 范围 | 时间 |\n");
            w.write("|---|------|----|----|------|------|------|\n");
            int i = 1;
            for (Finding f : findings) {
                w.write("| " + i++ + " | " + esc(f.type) + " | " + esc(f.key)
                        + " | " + esc(f.value) + " | " + esc(f.source)
                        + " | " + esc(f.scope) + " | " + ts(f.firstSeenAt) + " |\n");
            }
            w.flush();
        }
    }

    /** 导出 CSV */
    public static void exportCsv(Path file, List<Finding> findings) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            w.write("\uFEFF"); // BOM 兼容 Excel
            w.write("类型,键,值,来源,范围,严重等级,时间\n");
            for (Finding f : findings) {
                w.write(csv(f.type) + "," + csv(f.key) + "," + csv(f.value)
                        + "," + csv(f.source) + "," + csv(f.scope)
                        + "," + csv(f.severity) + "," + ts(f.firstSeenAt) + "\n");
            }
            w.flush();
        }
    }

    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("|", "\\|").replace("\n", " ").replace("\r", " ");
    }

    private static String csv(String s) {
        if (s == null) return "\"\"";
        String v = s.replace("\"", "\"\"");
        return "\"" + v + "\"";
    }
}
