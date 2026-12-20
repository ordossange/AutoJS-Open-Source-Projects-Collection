package ug.autoexpress.finalassesment.dao;

import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.ClinicService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClinicServiceDAO {
    public boolean addService(ClinicService service) {

        String sql = "INSERT INTO clinic_services " +
                "(service_name, description, service_price) " +
                "VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, service.getServiceName());
            statement.setString(2, service.getDescription());
            statement.setBigDecimal(3, service.getServicePrice());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //reading method
    public List<ClinicService> getAllServices() {

        List<ClinicService> services = new ArrayList<>();

        String sql = "SELECT * FROM clinic_services";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                ClinicService service = new ClinicService(
                        resultSet.getInt("service_id"),
                        resultSet.getString("service_name"),
                        resultSet.getString("description"),
                        resultSet.getBigDecimal("service_price"),
                        resultSet.getTimestamp("created_at").toLocalDateTime()
                );

                services.add(service);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return services;
    }

    // updating method
    public boolean updateService(int serviceId, ClinicService service) {

        String sql = "UPDATE clinic_services SET " +
                "service_name = ?, description = ?, service_price = ? " +
                "WHERE service_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, service.getServiceName());
            statement.setString(2, service.getDescription());
            statement.setBigDecimal(3, service.getServicePrice());
            statement.setInt(4, serviceId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    // deleting method

    public boolean deleteService(int serviceId) {

        String sql = "DELETE FROM clinic_services WHERE service_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, serviceId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}