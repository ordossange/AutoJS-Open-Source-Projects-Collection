package ug.autoexpress.finalassesment.Services;
import ug.autoexpress.finalassesment.database.DatabaseConnection;
import ug.autoexpress.finalassesment.dao.CustomerDAO;
import ug.autoexpress.finalassesment.dao.ProductDAO;
import ug.autoexpress.finalassesment.models.Customer;
import ug.autoexpress.finalassesment.models.Product;
import ug.autoexpress.finalassesment.models.SaleItem;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
public class CashSaleService {
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final ProductDAO productDAO = new ProductDAO();

    public void displayCashSaleInterface() {

        System.out.println("\n========== CASH SALE ==========");

        // Display customers
        System.out.println("\nAVAILABLE CUSTOMERS");

        try {
            List<Customer> customers = customerDAO.getAllCustomers();

            for (Customer customer : customers) {
                System.out.println(
                        "ID: " + customer.getCustomerId()
                                + " | Name: " + customer.getFirstName()
                                + " " + customer.getLastname()
                                + " | Phone: " + customer.getPhone()
                );
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving customers: " + e.getMessage());
            return;
        }

        // Display products
        System.out.println("\nAVAILABLE PRODUCTS");

        List<Product> products = productDAO.getAllProducts();

        for (Product product : products) {

            System.out.println(
                    "ID: " + product.getProductId()
                            + " | Name: " + product.getName()
                            + " | Price: UGX " + product.getUnitPrice()
                            + " | Stock: " + product.getQuantity()
            );
        }

        System.out.println("===============================");
    }
    private Customer selectCustomer(Scanner scanner) {

        try {
            List<Customer> customers = customerDAO.getAllCustomers();

            if (customers.isEmpty()) {
                System.out.println("No customers registered.");
                return null;
            }

            System.out.println("\nSELECT CUSTOMER");

            for (Customer customer : customers) {
                System.out.println(
                        customer.getCustomerId() + ". "
                                + customer.getFirstName() + " "
                                + customer.getLastname()
                );
            }

            System.out.print("Enter Customer ID: ");
            int customerId = scanner.nextInt();

            for (Customer customer : customers) {
                if (customer.getCustomerId() == customerId) {
                    return customer;
                }
            }

            System.out.println("Customer not found.");
            return null;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
    private SaleItem selectProduct(Scanner scanner) {

        List<Product> products = productDAO.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return null;
        }

        System.out.println("\nSELECT PRODUCT");

        for (Product product : products) {
            System.out.println(
                    "ID: " + product.getProductId()
                            + " | " + product.getName()
                            + " | Price: UGX " + product.getUnitPrice()
                            + " | Stock: " + product.getQuantity()
            );
        }

        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();

        Product selectedProduct = null;

        for (Product product : products) {
            if (product.getProductId() == productId) {
                selectedProduct = product;
                break;
            }
        }

        if (selectedProduct == null) {
            System.out.println("Product not found.");
            return null;
        }

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();

        if (quantity <= 0 || quantity > selectedProduct.getQuantity()) {
            System.out.println("Invalid quantity or insufficient stock.");
            return null;
        }

        return new SaleItem(
                0,
                0,
                selectedProduct.getProductId(),
                quantity,
                selectedProduct.getUnitPrice()
        );
    }
    private BigDecimal calculateSubtotal(SaleItem item) {

        return item.getUnitPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));
    }
    private List<SaleItem> selectProducts(Scanner scanner) {

        List<SaleItem> items = new ArrayList<>();

        while (true) {

            System.out.println("\nEnter 0 as Product ID to finish.");

            List<Product> products = productDAO.getAllProducts();

            for (Product product : products) {
                System.out.println(
                        "ID: " + product.getProductId()
                                + " | " + product.getName()
                                + " | Price: UGX " + product.getUnitPrice()
                                + " | Stock: " + product.getQuantity()
                );
            }

            System.out.print("Enter Product ID: ");
            int productId = scanner.nextInt();

            if (productId == 0) {
                break;
            }

            Product selectedProduct = null;

            for (Product product : products) {
                if (product.getProductId() == productId) {
                    selectedProduct = product;
                    break;
                }
            }

            if (selectedProduct == null) {
                System.out.println("Product not found.");
                continue;
            }

            System.out.print("Enter Quantity: ");
            int quantity = scanner.nextInt();

            if (quantity <= 0 ||
                    quantity > selectedProduct.getQuantity()) {
                System.out.println("Invalid quantity or insufficient stock.");
                continue;
            }

            items.add(new SaleItem(
                    0,
                    0,
                    selectedProduct.getProductId(),
                    quantity,
                    selectedProduct.getUnitPrice()
            ));

            System.out.println("Product added to sale!");
        }

        return items;
    }
    private BigDecimal calculateTotal(List<SaleItem> items) {

        BigDecimal total = BigDecimal.ZERO;

        for (SaleItem item : items) {

            BigDecimal subtotal = item.getUnitPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            total = total.add(subtotal);
        }

        return total;
    }
    private void displaySaleSummary(
            Customer customer,
            List<SaleItem> items,
            BigDecimal total) {

        System.out.println("\n========== CASH SALE SUMMARY ==========");

        System.out.println("Customer: "
                + customer.getFirstName() + " "
                + customer.getLastname());

        System.out.println("---------------------------------------");

        for (SaleItem item : items) {

            BigDecimal subtotal = calculateSubtotal(item);

            System.out.println(
                    "Product ID: " + item.getProductId()
                            + " | Quantity: " + item.getQuantity()
                            + " | Unit Price: UGX " + item.getUnitPrice()
                            + " | Subtotal: UGX " + subtotal
            );
        }

        System.out.println("---------------------------------------");
        System.out.println("TOTAL AMOUNT: UGX " + total);
        System.out.println("=======================================");
    }
    private boolean confirmSale(Scanner scanner) {

        System.out.print("\nConfirm this cash sale? (1 = Yes, 2 = No): ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            return true;
        }

        System.out.println("Cash sale cancelled.");
        return false;
    }
    private boolean processCashSale(
            Customer customer,
            List<SaleItem> items,
            BigDecimal total) {

        String saleSql = """
            INSERT INTO sales
            (customer_id, sale_date, total_amount, sale_type)
            VALUES (?, ?, ?, ?)
            """;

        String itemSql = """
            INSERT INTO sale_items
            (sale_id, product_id, quantity, unit_price)
            VALUES (?, ?, ?, ?)
            """;

        String stockSql = """
            UPDATE products
            SET quantity = quantity - ?
            WHERE product_id = ? AND quantity >= ?
            """;

        String paymentSql = """
            INSERT INTO payments
            (sale_id, amount_paid, payment_method)
            VALUES (?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int saleId;

                // 1. Save the main sale
                try (PreparedStatement statement =
                             connection.prepareStatement(
                                     saleSql, Statement.RETURN_GENERATED_KEYS)) {

                    statement.setInt(1, customer.getCustomerId());
                    statement.setTimestamp(
                            2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
                    statement.setBigDecimal(3, total);
                    statement.setString(4, "CASH");

                    statement.executeUpdate();

                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Sale ID was not generated.");
                        }

                        saleId = keys.getInt(1);
                    }
                }

                // 2. Save sale items and reduce stock
                try (PreparedStatement itemStatement =
                             connection.prepareStatement(itemSql);
                     PreparedStatement stockStatement =
                             connection.prepareStatement(stockSql)) {

                    for (SaleItem item : items) {

                        stockStatement.setInt(1, item.getQuantity());
                        stockStatement.setInt(2, item.getProductId());
                        stockStatement.setInt(3, item.getQuantity());

                        if (stockStatement.executeUpdate() == 0) {
                            throw new SQLException(
                                    "Insufficient stock for product ID: "
                                            + item.getProductId());
                        }

                        itemStatement.setInt(1, saleId);
                        itemStatement.setInt(2, item.getProductId());
                        itemStatement.setInt(3, item.getQuantity());
                        itemStatement.setBigDecimal(4, item.getUnitPrice());

                        itemStatement.executeUpdate();
                    }
                }

                // 3. Record full cash payment
                try (PreparedStatement paymentStatement =
                             connection.prepareStatement(paymentSql)) {

                    paymentStatement.setInt(1, saleId);
                    paymentStatement.setBigDecimal(2, total);
                    paymentStatement.setString(3, "Cash");

                    paymentStatement.executeUpdate();
                }

                // 4. Confirm all database operations
                connection.commit();

                System.out.println("\nCash sale recorded successfully!");
                System.out.println("Sale ID: " + saleId);
                System.out.println("Amount Paid: UGX " + total);

                return true;

            } catch (SQLException e) {

                connection.rollback();

                System.out.println("Cash sale failed: " + e.getMessage());
                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }
    public void makeCashSale(Scanner scanner) {

        System.out.println("\n========== NEW CASH SALE ==========");

        // 1. Select customer
        Customer customer = selectCustomer(scanner);

        if (customer == null) {
            return;
        }

        // 2. Select products
        List<SaleItem> items = selectProducts(scanner);

        if (items.isEmpty()) {
            System.out.println("No products selected. Sale cancelled.");
            return;
        }

        // 3. Calculate total
        BigDecimal total = calculateTotal(items);

        // 4. Display summary
        displaySaleSummary(customer, items, total);

        // 5. Confirm sale
        if (!confirmSale(scanner)) {
            return;
        }

        // 6. Save sale and payment
        processCashSale(customer, items, total);
    }
}