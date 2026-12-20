package ug.autoexpress.finalassesment.dao;

import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.Sale;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class SaleDAO {

    public boolean addSale(Sale sale) {

        String sql = "INSERT INTO sales " +
                "(customer_id, sale_date, total_amount, sale_type) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement (
                     sql,
                     java.sql.Statement.RETURN_GENERATED_KEYS
             ))
             {

            if (sale.getCustomerId() == 0) {
                statement.setNull(1, java.sql.Types.INTEGER);
            } else {
                statement.setInt(1, sale.getCustomerId());
            }

            if (sale.getSaleDate() == null) {
                statement.setTimestamp(2, null);
            } else {
                statement.setTimestamp(2, Timestamp.valueOf(sale.getSaleDate()));
            }

            statement.setBigDecimal(3, sale.getTotalAmount());
            statement.setString(4, sale.getSaleType());

                 int rows = statement.executeUpdate();

                 if (rows > 0) {

                     ResultSet keys = statement.getGeneratedKeys();

                     if (keys.next()) {
                         sale.setSaleId(keys.getInt(1));
                     }

                     return true;
                 }

                 return false;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //read method
    public List<Sale> getAllSales() {

        List<Sale> sales = new ArrayList<>();

        String sql = "SELECT * FROM sales";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                int customerId = resultSet.getInt("customer_id");

                if (resultSet.wasNull()) {
                    customerId = 0;
                }

                Timestamp timestamp = resultSet.getTimestamp("sale_date");

                Sale sale = new Sale(
                        resultSet.getInt("sale_id"),
                        customerId,
                        timestamp == null ? null : timestamp.toLocalDateTime(),
                        resultSet.getBigDecimal("total_amount"),
                        resultSet.getString("sale_type")
                );

                sales.add(sale);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sales;
    }
    //update method
    public boolean updateSale(int saleId, Sale sale) {

        String sql = "UPDATE sales SET customer_id = ?, " +
                "sale_date = ?, total_amount = ?, sale_type = ? " +
                "WHERE sale_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (sale.getCustomerId() == 0) {
                statement.setNull(1, java.sql.Types.INTEGER);
            } else {
                statement.setInt(1, sale.getCustomerId());
            }

            if (sale.getSaleDate() == null) {
                statement.setTimestamp(2, null);
            } else {
                statement.setTimestamp(2, Timestamp.valueOf(sale.getSaleDate()));
            }

            statement.setBigDecimal(3, sale.getTotalAmount());
            statement.setString(4, sale.getSaleType());
            statement.setInt(5, saleId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //delete method
    public boolean deleteSale(int saleId) {

        String sql = "DELETE FROM sales WHERE sale_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, saleId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}