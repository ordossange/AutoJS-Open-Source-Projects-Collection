package ug.autoexpress.finalassesment.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


    public class DatabaseConnection {

        public static Connection getConnection() throws SQLException {

            String url = "jdbc:mysql://127.0.0.1:3306/autoxpress_db";
            String username = "root";
            String password = System.getenv("DB_PASSWORD");

            return DriverManager.getConnection(url, username, password);
        }

}