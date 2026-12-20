package ug.autoexpress.finalassesment.dao;
import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // CREATE: Add a new user
    public void addUser(User user) {

        String sql = "INSERT INTO users " +
                "(first_name, last_name, username, email, password, role, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, user.getFirstName());
            statement.setString(2, user.getLastName());
            statement.setString(3, user.getUsername());
            statement.setString(4, user.getEmail());
            statement.setString(5, user.getPassword());
            statement.setString(6, user.getRole());
            statement.setString(7, user.getStatus());

            statement.executeUpdate();

            System.out.println("User registered successfully!");

        } catch (SQLException e) {
            System.out.println("Error registering user: " + e.getMessage());
        }
    }
    //read method
    // READ: Retrieve all users
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Timestamp timestamp = resultSet.getTimestamp("created_at");

                User user = new User(
                        resultSet.getInt("user_id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("username"),
                        resultSet.getString("email"),
                        resultSet.getString("password"),
                        resultSet.getString("role"),
                        resultSet.getString("status"),
                        timestamp == null ? null : timestamp.toLocalDateTime()
                );

                users.add(user);
            }

        } catch (SQLException e) {
            System.out.println("Error reading users: " + e.getMessage());
        }

        return users;
    }
  //update users
  // UPDATE: Modify an existing user
  public void updateUser(int userId, User user) {

      String sql = "UPDATE users SET first_name = ?, last_name = ?, " +
              "username = ?, email = ?, password = ?, role = ?, status = ? " +
              "WHERE user_id = ?";

      try (Connection connection = DatabaseConnection.getConnection();
           PreparedStatement statement = connection.prepareStatement(sql)) {

          statement.setString(1, user.getFirstName());
          statement.setString(2, user.getLastName());
          statement.setString(3, user.getUsername());
          statement.setString(4, user.getEmail());
          statement.setString(5, user.getPassword());
          statement.setString(6, user.getRole());
          statement.setString(7, user.getStatus());
          statement.setInt(8, userId);

          int rowsUpdated = statement.executeUpdate();

          if (rowsUpdated > 0) {
              System.out.println("User updated successfully!");
          } else {
              System.out.println("No user found with ID: " + userId);
          }

      } catch (SQLException e) {
          System.out.println("Error updating user: " + e.getMessage());
      }
  }
  //delete method
  // DELETE: Remove a user
  public void deleteUser(int userId) {

      String sql = "DELETE FROM users WHERE user_id = ?";

      try (Connection connection = DatabaseConnection.getConnection();
           PreparedStatement statement = connection.prepareStatement(sql)) {

          statement.setInt(1, userId);

          int rowsDeleted = statement.executeUpdate();

          if (rowsDeleted > 0) {
              System.out.println("User deleted successfully!");
          } else {
              System.out.println("No user found with ID: " + userId);
          }

      } catch (SQLException e) {
          System.out.println("Error deleting user: " + e.getMessage());
      }
  }
}