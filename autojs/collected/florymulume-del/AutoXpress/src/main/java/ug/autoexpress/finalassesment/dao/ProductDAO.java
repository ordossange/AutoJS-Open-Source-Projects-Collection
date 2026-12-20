package ug.autoexpress.finalassesment.dao;

import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.models.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products " +
                "(sku, name, category, description, unit_price, quantity) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getSku());
            statement.setString(2, product.getName());
            statement.setString(3, product.getCategory());
            statement.setString(4, product.getDescription());
            statement.setBigDecimal(5, product.getUnitPrice());
            statement.setInt(6, product.getQuantity());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //display all products
    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Timestamp timestamp = resultSet.getTimestamp("created_at");

                Product product = new Product(
                        resultSet.getInt("product_id"),
                        resultSet.getString("sku"),
                        resultSet.getString("name"),
                        resultSet.getString("category"),
                        resultSet.getString("description"),
                        resultSet.getBigDecimal("unit_price"),
                        resultSet.getInt("quantity"),
                        timestamp == null ? null : timestamp.toLocalDateTime()
                );

                products.add(product);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }
    //updatemethod
    public boolean updateProduct(int productId, Product product) {

        String sql = "UPDATE products SET sku = ?, name = ?, category = ?, " +
                "description = ?, unit_price = ?, quantity = ? " +
                "WHERE product_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, product.getSku());
            statement.setString(2, product.getName());
            statement.setString(3, product.getCategory());
            statement.setString(4, product.getDescription());
            statement.setBigDecimal(5, product.getUnitPrice());
            statement.setInt(6, product.getQuantity());
            statement.setInt(7, productId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //delete method
    public boolean deleteProduct(int productId) {

        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean reduceStock(int productId, int quantity) {

        String sql = "UPDATE products " +
                "SET quantity = quantity - ? " +
                "WHERE product_id = ? AND quantity >= ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, quantity);
            statement.setInt(2, productId);
            statement.setInt(3, quantity);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
