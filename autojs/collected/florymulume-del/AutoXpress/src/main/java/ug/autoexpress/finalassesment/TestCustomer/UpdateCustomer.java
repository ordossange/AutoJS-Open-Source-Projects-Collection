package ug.autoexpress.finalassesment.TestCustomer;

import ug.autoexpress.finalassesment.dao.CustomerDAO;
import ug.autoexpress.finalassesment.models.Customer;

public class UpdateCustomer {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();

        Customer updatedCustomer = new Customer(
                "John",
                "Mugisha",
                "0700000000",
                "john@gmail.com",
                "Kampala",
                "REGULAR"
        );

        boolean updated = customerDAO.updateCustomer(1, updatedCustomer);

        if (updated) {
            System.out.println("Customer updated successfully!");
        } else {
            System.out.println("Customer not found or update failed.");
        }
    }
}