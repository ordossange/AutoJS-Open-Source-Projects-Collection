package ug.autoexpress.finalassesment.dao;

import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.ImportBatch;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Date;

import java.util.ArrayList;
import java.util.List;

public class ImportBatchDAO {
    public boolean addImportBatch(ImportBatch batch) {

        String sql = "INSERT INTO import_batches " +
                "(supplier_id, import_date, country_of_origin, total_cost) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, batch.getSupplierId());
            statement.setDate(2, Date.valueOf(batch.getImportDate()));
            statement.setString(3, batch.getCountryOfOrigin());
            statement.setBigDecimal(4, batch.getTotalCost());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //read method
    public List<ImportBatch> getAllImportBatches() {

        List<ImportBatch> batches = new ArrayList<>();

        String sql = "SELECT * FROM import_batches";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Timestamp timestamp = resultSet.getTimestamp("created_at");

                ImportBatch batch = new ImportBatch(
                        resultSet.getInt("batch_id"),
                        resultSet.getInt("supplier_id"),
                        resultSet.getDate("import_date").toLocalDate(),
                        resultSet.getString("country_of_origin"),
                        resultSet.getBigDecimal("total_cost"),
                        timestamp == null ? null : timestamp.toLocalDateTime()
                );

                batches.add(batch);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return batches;
    }

    //update method
    public boolean updateImportBatch(int batchId, ImportBatch batch) {

        String sql = "UPDATE import_batches SET supplier_id = ?, import_date = ?, " +
                "country_of_origin = ?, total_cost = ? WHERE batch_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, batch.getSupplierId());
            statement.setDate(2, Date.valueOf(batch.getImportDate()));
            statement.setString(3, batch.getCountryOfOrigin());
            statement.setBigDecimal(4, batch.getTotalCost());
            statement.setInt(5, batchId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
  //delete method
  public boolean deleteImportBatch(int batchId) {

      String sql = "DELETE FROM import_batches WHERE batch_id = ?";

      try (Connection connection = DatabaseConnection.getConnection();
           PreparedStatement statement = connection.prepareStatement(sql)) {

          statement.setInt(1, batchId);

          return statement.executeUpdate() > 0;

      } catch (SQLException e) {
          e.printStackTrace();
          return false;
      }
  }
}