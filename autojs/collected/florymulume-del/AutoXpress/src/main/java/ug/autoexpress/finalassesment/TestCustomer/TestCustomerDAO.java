package ug.autoexpress.finalassesment.TestCustomer;

import ug.autoexpress.finalassesment.dao.CustomerDAO;
import ug.autoexpress.finalassesment.models.Customer;

import java.sql.SQLException;

public class TestCustomerDAO {

    public static void main(String[] args) {

        Customer customer = new Customer(
                          1,
                "eden",
                "Mulume",
                "074403292",
                "eden@gmail.com",
                "Kampala",
                "REGULAR"
        );

        CustomerDAO customerDAO = new CustomerDAO();

        try {
            customerDAO.addCustomer(customer);

            System.out.println("Customer registered successfully!");

        } catch (SQLException e) {
            System.out.println("Failed to register customer.");
            e.printStackTrace();
        }
    }
}