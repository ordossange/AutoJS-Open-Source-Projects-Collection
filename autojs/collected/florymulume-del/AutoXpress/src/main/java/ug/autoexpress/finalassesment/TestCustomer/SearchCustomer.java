package ug.autoexpress.finalassesment.TestCustomer;

import ug.autoexpress.finalassesment.dao.CustomerDAO;
import ug.autoexpress.finalassesment.models.Customer;

public class SearchCustomer {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();

        Customer customer = customerDAO.getCustomerById(3);

        if (customer != null) {

            System.out.println("Customer found!");
            System.out.println("First name: " + customer.getFirstName());
            System.out.println("Last name: " + customer.getLastname());
            System.out.println("Phone: " + customer.getPhone());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Address: " + customer.getAddress());
            System.out.println("Customer type: " + customer.getCustomerType());

        } else {
            System.out.println("Customer not found!");
        }
    }
}