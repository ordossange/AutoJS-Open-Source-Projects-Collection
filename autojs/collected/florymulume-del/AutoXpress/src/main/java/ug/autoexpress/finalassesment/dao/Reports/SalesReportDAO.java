package ug.autoexpress.finalassesment.dao.Reports;
import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.Reports.SalesReport;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SalesReportDAO {

    public List<SalesReport> getSalesReport() {

        List<SalesReport> reports = new ArrayList<>();

        String sql = """
                SELECT
                    s.sale_id,
                    CONCAT(c.first_name, ' ', c.lastname) AS customer_name,
                    CONCAT(u.first_name, ' ', u.last_name) AS employee_name,
                    u.role,
                    p.name AS product_name,
                    si.quantity,
                    si.unit_price,
                    (si.quantity * si.unit_price) AS subtotal,
                    s.total_amount,
                    s.sale_type,
                    s.sale_date
                FROM sales s
                LEFT JOIN customers c ON s.customer_id = c.customer_id
                LEFT JOIN users u ON s.user_id = u.user_id
                LEFT JOIN sale_items si ON s.sale_id = si.sale_id
                LEFT JOIN products p ON si.product_id = p.product_id
                ORDER BY s.sale_id
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                SalesReport report = new SalesReport(
                        resultSet.getInt("sale_id"),
                        resultSet.getString("customer_name"),
                        resultSet.getString("employee_name"),
                        resultSet.getString("role"),
                        resultSet.getString("product_name"),
                        resultSet.getInt("quantity"),
                        resultSet.getBigDecimal("unit_price"),
                        resultSet.getBigDecimal("subtotal"),
                        resultSet.getBigDecimal("total_amount"),
                        resultSet.getString("sale_type"),
                        resultSet.getTimestamp("sale_date")
                );

                reports.add(report);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving sales report: " + e.getMessage());
        }

        return reports;
    }
}