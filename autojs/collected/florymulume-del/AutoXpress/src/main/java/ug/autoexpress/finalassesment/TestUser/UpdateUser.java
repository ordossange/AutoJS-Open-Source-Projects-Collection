package ug.autoexpress.finalassesment.TestUser;
import ug.autoexpress.finalassesment.dao.UserDAO;
import ug.autoexpress.finalassesment.models.User;

import java.time.LocalDateTime;

public class UpdateUser {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        User updatedUser = new User(
                1,
                "John",
                "Smith",
                "johnsmith02",
                "johnymith@example.com",
                "password123",
                "MANAGER",
                "ACTIVE",
                LocalDateTime.now()
        );

        userDAO.updateUser(1, updatedUser);
    }
}