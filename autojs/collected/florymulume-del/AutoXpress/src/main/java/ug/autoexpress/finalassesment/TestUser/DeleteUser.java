package ug.autoexpress.finalassesment.TestUser;
import ug.autoexpress.finalassesment.dao.UserDAO;

public class DeleteUser {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        // Delete user with ID 1
        userDAO.deleteUser(1);
    }
}