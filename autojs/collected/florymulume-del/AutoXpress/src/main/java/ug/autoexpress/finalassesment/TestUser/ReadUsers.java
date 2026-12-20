package ug.autoexpress.finalassesment.TestUser;
import ug.autoexpress.finalassesment.dao.UserDAO;
import ug.autoexpress.finalassesment.models.User;

import java.util.List;

public class ReadUsers {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        List<User> users = userDAO.getAllUsers();

        for (User user : users) {

            System.out.println("User ID: " + user.getUserId());
            System.out.println("First Name: " + user.getFirstName());
            System.out.println("Last Name: " + user.getLastName());
            System.out.println("Username: " + user.getUsername());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Role: " + user.getRole());
            System.out.println("Status: " + user.getStatus());

            System.out.println("-------------------------");
        }
    }
}