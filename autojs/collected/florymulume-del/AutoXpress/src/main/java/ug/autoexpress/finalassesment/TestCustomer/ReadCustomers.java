package ug.autoexpress.finalassesment.TestCustomer;

import ug.autoexpress.finalassesment.dao.CustomerDAO;
import ug.autoexpress.finalassesment.models.Customer;

import java.sql.SQLException;
import java.util.List;

public class ReadCustomers {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();

        try {
            List<Customer> customers = customerDAO.getAllCustomers();

            for (Customer customer : customers) {

                System.out.println("First Name: " + customer.getFirstName());
                System.out.println("Last Name: " + customer.getLastname());
                System.out.println("Phone: " + customer.getPhone());
                System.out.println("Email: " + customer.getEmail());
                System.out.println("Address: " + customer.getAddress());
                System.out.println("Customer Type: " + customer.getCustomerType());

                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Failed to retrieve customers.");
            e.printStackTrace();
        }
    }
}