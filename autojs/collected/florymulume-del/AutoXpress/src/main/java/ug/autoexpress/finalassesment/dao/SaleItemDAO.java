package ug.autoexpress.finalassesment.dao;
import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.SaleItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SaleItemDAO {
    public boolean addSaleItem(SaleItem item) {

        String sql = "INSERT INTO sale_items " +
                "(sale_id, product_id, quantity, unit_price) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, item.getSaleId());
            statement.setInt(2, item.getProductId());
            statement.setInt(3, item.getQuantity());
            statement.setBigDecimal(4, item.getUnitPrice());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //read method
    public List<SaleItem> getAllSaleItems() {

        List<SaleItem> items = new ArrayList<>();

        String sql = "SELECT * FROM sale_items";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                SaleItem item = new SaleItem(
                        resultSet.getInt("sale_item_id"),
                        resultSet.getInt("sale_id"),
                        resultSet.getInt("product_id"),
                        resultSet.getInt("quantity"),
                        resultSet.getBigDecimal("unit_price")
                );

                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }
    //update method
    public boolean updateSaleItem(int saleItemId, SaleItem item) {

        String sql = "UPDATE sale_items SET sale_id = ?, " +
                "product_id = ?, quantity = ?, unit_price = ? " +
                "WHERE sale_item_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, item.getSaleId());
            statement.setInt(2, item.getProductId());
            statement.setInt(3, item.getQuantity());
            statement.setBigDecimal(4, item.getUnitPrice());
            statement.setInt(5, saleItemId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //delete method
    public boolean deleteSaleItem(int saleItemId) {

        String sql = "DELETE FROM sale_items WHERE sale_item_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, saleItemId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}