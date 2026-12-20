package ug.autoexpress.finalassesment.dao;

import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.ClinicTransaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


public class ClinicTransactionDAO {

    public boolean addTransaction(ClinicTransaction transaction) {

        String sql = "INSERT INTO clinic_transactions " +
                "(customer_id, service_id, service_date, quantity, total_amount) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, transaction.getCustomerId());
            statement.setInt(2, transaction.getServiceId());

            if (transaction.getServiceDate() == null) {
                statement.setTimestamp(3, null);
            } else {
                statement.setTimestamp(
                        3,
                        Timestamp.valueOf(transaction.getServiceDate())
                );
            }

            statement.setInt(4, transaction.getQuantity());
            statement.setBigDecimal(5, transaction.getTotalAmount());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //display all transaction
    public List<ClinicTransaction> getAllTransactions() {

        List<ClinicTransaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM clinic_transactions";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                ClinicTransaction transaction = new ClinicTransaction(
                        resultSet.getInt("transaction_id"),
                        resultSet.getInt("customer_id"),
                        resultSet.getInt("service_id"),
                        resultSet.getTimestamp("service_date").toLocalDateTime(),
                        resultSet.getInt("quantity"),
                        resultSet.getBigDecimal("total_amount")
                );

                transactions.add(transaction);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }
    //updating
    public boolean updateTransaction(int transactionId, ClinicTransaction transaction) {

        String sql = "UPDATE clinic_transactions SET customer_id = ?, service_id = ?, " +
                "service_date = ?, quantity = ?, total_amount = ? WHERE transaction_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, transaction.getCustomerId());
            statement.setInt(2, transaction.getServiceId());

            if (transaction.getServiceDate() == null) {
                statement.setTimestamp(3, null);
            } else {
                statement.setTimestamp(3, Timestamp.valueOf(transaction.getServiceDate()));
            }

            statement.setInt(4, transaction.getQuantity());
            statement.setBigDecimal(5, transaction.getTotalAmount());
            statement.setInt(6, transactionId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //deleting method
    public boolean deleteTransaction(int transactionId) {

        String sql = "DELETE FROM clinic_transactions WHERE transaction_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, transactionId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}