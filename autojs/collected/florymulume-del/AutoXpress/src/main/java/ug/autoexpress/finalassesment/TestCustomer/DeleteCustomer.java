package ug.autoexpress.finalassesment.TestCustomer;
import ug.autoexpress.finalassesment.dao.CustomerDAO;

public class DeleteCustomer {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();

        boolean deleted = customerDAO.deleteCustomer(2);

        if (deleted) {
            System.out.println("Customer deleted successfully!");
        } else {
            System.out.println("Customer not found or deletion failed.");
        }
    }
}