 package ug.autoexpress.finalassesment.dao;

import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.BatchItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

 public class BatchItemDAO {

 public boolean addBatchItem(BatchItem item) {

    String sql = "INSERT INTO batch_items " +
            "(batch_id, product_id, quantity, unit_cost) " +
            "VALUES (?, ?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, item.getBatchId());
        statement.setInt(2, item.getProductId());
        statement.setInt(3, item.getQuantity());
        statement.setBigDecimal(4, item.getUnitCost());

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
//read method
public List<BatchItem> getAllBatchItems() {

    List<BatchItem> items = new ArrayList<>();

    String sql = "SELECT * FROM batch_items";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {

        while (resultSet.next()) {

            BatchItem item = new BatchItem(
                    resultSet.getInt("batch_item_id"),
                    resultSet.getInt("batch_id"),
                    resultSet.getInt("product_id"),
                    resultSet.getInt("quantity"),
                    resultSet.getBigDecimal("unit_cost")
            );

            items.add(item);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return items;
}
//update method
public boolean updateBatchItem(int batchItemId, BatchItem item) {

    String sql = "UPDATE batch_items SET batch_id = ?, " +
            "product_id = ?, quantity = ?, unit_cost = ? " +
            "WHERE batch_item_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, item.getBatchId());
        statement.setInt(2, item.getProductId());
        statement.setInt(3, item.getQuantity());
        statement.setBigDecimal(4, item.getUnitCost());
        statement.setInt(5, batchItemId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
//delete method
public boolean deleteBatchItem(int batchItemId) {

    String sql = "DELETE FROM batch_items WHERE batch_item_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, batchItemId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
 }