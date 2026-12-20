package ug.autoexpress.finalassesment.dao;
import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO{
    public boolean addPayment(Payment payment) {

        String sql = "INSERT INTO payments " +
                "(sale_id, amount_paid, payment_method) " +
                "VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getSaleId());
            statement.setBigDecimal(2, payment.getAmountPaid());
            statement.setString(3, payment.getPaymentMethod());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
        //read method
        public List<Payment> getAllPayments() {

            List<Payment> payments = new ArrayList<>();

            String sql = "SELECT * FROM payments";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    Timestamp timestamp = resultSet.getTimestamp("payment_date");

                    Payment payment = new Payment(
                            resultSet.getInt("payment_id"),
                            resultSet.getInt("sale_id"),
                            resultSet.getBigDecimal("amount_paid"),
                            timestamp == null ? null : timestamp.toLocalDateTime(),
                            resultSet.getString("payment_method")
                    );

                    payments.add(payment);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return payments;
        }
        //update method
        public boolean updatePayment(int paymentId, Payment payment) {

            String sql = "UPDATE payments SET sale_id = ?, " +
                    "amount_paid = ?, payment_date = ?, payment_method = ? " +
                    "WHERE payment_id = ?";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, payment.getSaleId());
                statement.setBigDecimal(2, payment.getAmountPaid());

                if (payment.getPaymentDate() == null) {
                    statement.setTimestamp(3, null);
                } else {
                    statement.setTimestamp(
                            3, Timestamp.valueOf(payment.getPaymentDate())
                    );
                }

                statement.setString(4, payment.getPaymentMethod());
                statement.setInt(5, paymentId);

                return statement.executeUpdate() > 0;

            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
        //delete method
        public boolean deletePayment(int paymentId) {

            String sql = "DELETE FROM payments WHERE payment_id = ?";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, paymentId);

                return statement.executeUpdate() > 0;

            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
    }



