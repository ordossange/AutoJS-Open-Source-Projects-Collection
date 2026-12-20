package ug.autoexpress.finalassesment;
import ug.autoexpress.finalassesment.models.ImportBatch;
import ug.autoexpress.finalassesment.models.Customer;
import ug.autoexpress.finalassesment.models.ClinicService;
import ug.autoexpress.finalassesment.dao.ImportBatchDAO;
import ug.autoexpress.finalassesment.dao.CustomerDAO;
import ug.autoexpress.finalassesment.dao.ClinicServiceDAO;
import ug.autoexpress.finalassesment.dao.ClinicTransactionDAO;
import ug.autoexpress.finalassesment.dao.Reports.SalesReportDAO;
import ug.autoexpress.finalassesment.dao.SaleDAO;
import ug.autoexpress.finalassesment.dao.SaleItemDAO;
import ug.autoexpress.finalassesment.dao.ProductDAO;
import ug.autoexpress.finalassesment.models.Sale;
import ug.autoexpress.finalassesment.models.SaleItem;
import ug.autoexpress.finalassesment.models.Product;
import ug.autoexpress.finalassesment.models.ClinicTransaction;
import java.time.LocalDateTime;
import ug.autoexpress.finalassesment.models.Reports.SalesReport;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.sql.SQLException;
import ug.autoexpress.finalassesment.Services.CashSaleService;
import ug.autoexpress.finalassesment.Services.DeferredSaleService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {

            System.out.println("==============================");
            System.out.println("      AUTOXPRESS SYSTEM");
            System.out.println("==============================");

            System.out.println("1. Manage Customers");
            System.out.println("2. Record Imported Batch");
            System.out.println("3. Make Cash Sale");
            System.out.println("4. Make Deferred Sale");
            System.out.println("5. Tyre Clinic Services");
            System.out.println("6. View Sales Report");
            System.out.println("7. Exit");

            System.out.print("Choose an option: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("1. Add Customer");
                    System.out.println("2. View Customers");
                    System.out.print("Choose: ");

                    int customerChoice = scanner.nextInt();
                    scanner.nextLine();
                    CustomerDAO customerDAO = new CustomerDAO();
                    if (customerChoice == 1) {

                        System.out.print("First Name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Last Name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Phone: ");
                        String phone = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Address: ");
                        String address = scanner.nextLine();

                        System.out.print("Customer Type: ");
                        String customerType = scanner.nextLine();

                        Customer customer = new Customer(
                                firstName,
                                lastName,
                                phone,
                                email,
                                address,
                                customerType
                        );

                        try {
                            customerDAO.addCustomer(customer);
                            System.out.println("Customer saved successfully!");

                        } catch (SQLException e) {
                            System.out.println("Error saving customer: " + e.getMessage());
                        }

                        System.out.println("Customer saved successfully!");

                    }
                    else if (customerChoice == 2) {

                        try {
                            List<Customer> customers = customerDAO.getAllCustomers();

                            for (Customer customer : customers) {

                                System.out.println("Name: " +
                                        customer.getFirstName() + " " + customer.getLastname());

                                System.out.println("Phone: " + customer.getPhone());
                                System.out.println("Email: " + customer.getEmail());
                                System.out.println("Customer Type: " + customer.getCustomerType());

                                System.out.println("----------------------");
                            }

                        } catch (SQLException e) {
                            System.out.println("Error retrieving customers: " + e.getMessage());
                        }
                    }
                    try {

                        List<Customer> customers = customerDAO.getAllCustomers();

                        for (Customer customer : customers) {

                            System.out.println("Name: " +
                                    customer.getFirstName() + " " + customer.getLastname());

                            System.out.println("Phone: " + customer.getPhone());
                            System.out.println("Email: " + customer.getEmail());
                            System.out.println("Customer Type: " + customer.getCustomerType());

                            System.out.println("----------------------");
                        }

                    } catch (SQLException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 2:

                    System.out.print("Enter Supplier ID: ");
                    int supplierId = scanner.nextInt();

                    System.out.print("Enter Import Date (YYYY-MM-DD): ");
                    LocalDate importDate = LocalDate.parse(scanner.next());

                    scanner.nextLine();

                    System.out.print("Enter Country of Origin: ");
                    String country = scanner.nextLine();

                    System.out.print("Enter Total Cost: ");
                    BigDecimal totalCost = scanner.nextBigDecimal();

                    ImportBatch batch = new ImportBatch(
                            0,
                            supplierId,
                            importDate,
                            country,
                            totalCost,
                            LocalDateTime.now()
                    );

                    ImportBatchDAO importBatchDAO = new ImportBatchDAO();

                    boolean saved = importBatchDAO.addImportBatch(batch);

                    if (saved) {
                        System.out.println("Import batch saved successfully!");
                    } else {
                        System.out.println("Failed to save import batch.");
                    }

                    break;
                case 3:

                    CashSaleService cashSaleService = new CashSaleService();

                    cashSaleService.makeCashSale(scanner);

                    break;
                case 4: {
                    DeferredSaleService deferredSaleService =
                            new DeferredSaleService();

                    try {
                        deferredSaleService.makeDeferredSale(scanner);
                    } catch (SQLException e) {
                        System.out.println("Database error: " + e.getMessage());
                    }

                    break;
                }
                case 5: {

                    ClinicServiceDAO clinicServiceDAO = new ClinicServiceDAO();

                    List<ClinicService> services = clinicServiceDAO.getAllServices();

                    System.out.println("========== TYRE CLINIC SERVICES ==========");
                    System.out.println("1. View Available Services");
                    System.out.println("2. Register Clinic transaction");
                    System.out.print("Choose an option: ");

                    int clinicChoice = scanner.nextInt();
                    if (clinicChoice == 1) {
                        for (ClinicService service : services) {

                            System.out.println("Service ID: " + service.getServiceId());
                            System.out.println("Service Name: " + service.getServiceName());
                            System.out.println("Description: " + service.getDescription());
                            System.out.println("Price: UGX " + service.getServicePrice());

                            System.out.println("----------------------------");
                        }
                    }else if (clinicChoice == 2) {

                        System.out.print("Enter Customer ID: ");
                        int customerId = scanner.nextInt();

                        System.out.print("Enter Service ID: ");
                        int serviceId = scanner.nextInt();

                        System.out.print("Enter Quantity: ");
                        int quantity = scanner.nextInt();
                        ClinicService selectedService = null;

                        for (ClinicService service : services) {

                            if (service.getServiceId() == serviceId) {
                                selectedService = service;
                                break;
                            }
                        }

                        if (selectedService != null) {

                            BigDecimal totalAmount = selectedService.getServicePrice()
                                    .multiply(BigDecimal.valueOf(quantity));

                            System.out.println("Service: " + selectedService.getServiceName());
                            System.out.println("Total Amount: UGX " + totalAmount);
                            ClinicTransaction transaction = new ClinicTransaction(
                                    0,
                                    customerId,
                                    serviceId,
                                    LocalDateTime.now(),
                                    quantity,
                                    totalAmount
                            );

                            ClinicTransactionDAO transactionDAO = new ClinicTransactionDAO();

                            boolean saved1 = transactionDAO.addTransaction(transaction);

                            if (saved1) {
                                System.out.println("Clinic transaction recorded successfully!");
                            } else {
                                System.out.println("Failed to record clinic transaction.");
                            }

                        } else {
                            System.out.println("Service not found.");
                        }

                    }

                    break;
                }
                case 6:

                    SalesReportDAO salesReportDAO = new SalesReportDAO();

                    List<SalesReport> reports = salesReportDAO.getSalesReport();

                    for (SalesReport report : reports) {

                        System.out.println("Sale ID: " + report.getSaleId());
                        System.out.println("Customer: " + report.getCustomerName());
                        System.out.println("Employee: " + report.getEmployeeName());
                        System.out.println("Product: " + report.getProductName());
                        System.out.println("Quantity: " + report.getQuantity());
                        System.out.println("Total Amount: " + report.getTotalAmount());
                        System.out.println("Sale Date: " + report.getSaleDate());

                        System.out.println("--------------------------");
                    }

                    break;
                case 7:
                    System.out.println("Thank you for using AutoXpress!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

        } while (choice != 7);

        scanner.close();
    }
}