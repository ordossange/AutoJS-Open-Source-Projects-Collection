package ug.autoexpress.finalassesment.TestUser;
import ug.autoexpress.finalassesment.dao.UserDAO;
import ug.autoexpress.finalassesment.models.User;

import java.time.LocalDateTime;

public class TestUser {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        User user = new User(
                0,
                "John",
                "Smith",
                "johnsmith01",
                "johnsmith@example.com",
                "password123",
                "CASHIER",
                "ACTIVE",
                LocalDateTime.now()
        );

        userDAO.addUser(user);
    }
}