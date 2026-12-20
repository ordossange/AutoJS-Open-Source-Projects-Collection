package autoxpress.controller;

import java.sql.Date;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

// urls for the reports, they read from the views we made in the migration
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final JdbcTemplate jdbc;

    public ReportController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/low-stock")
    public List<Map<String, Object>> lowStock() {
        return jdbc.queryForList("SELECT * FROM v_low_stock ORDER BY qty_in_stock");
    }

    @GetMapping("/debtors")
    public List<Map<String, Object>> debtors() {
        return jdbc.queryForList("SELECT * FROM v_debtors ORDER BY due_date");
    }

    @GetMapping("/profit")
    public List<Map<String, Object>> profit() {
        return jdbc.queryForList("SELECT * FROM v_profit ORDER BY profit DESC");
    }

    @GetMapping("/clinic")
    public List<Map<String, Object>> clinic() {
        String sql = "SELECT service_type, COUNT(*) AS jobs, "
                + "SUM(CASE WHEN is_paid THEN charge ELSE 0 END) AS paid, "
                + "SUM(CASE WHEN is_paid THEN 0 ELSE charge END) AS not_paid "
                + "FROM clinic_job GROUP BY service_type";
        return jdbc.queryForList(sql);
    }

    // example: /api/reports/sales?from=2026-11-01&to=2026-11-30
    @GetMapping("/sales")
    public List<Map<String, Object>> sales(@RequestParam String from, @RequestParam String to) {
        String sql = "SELECT payment_type, COUNT(*) AS sales, SUM(total_amount) AS total, SUM(amount_paid) AS paid "
                + "FROM sale WHERE sale_date BETWEEN ? AND ? GROUP BY payment_type";
        return jdbc.queryForList(sql, Date.valueOf(from), Date.valueOf(to));
    }
}
