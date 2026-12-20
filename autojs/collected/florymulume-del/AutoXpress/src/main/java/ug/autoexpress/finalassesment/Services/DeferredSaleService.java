package ug.autoexpress.finalassesment.Services;
import ug.autoexpress.finalassesment.dao.CustomerDAO;
import ug.autoexpress.finalassesment.dao.ProductDAO;
import ug.autoexpress.finalassesment.models.Customer;
import ug.autoexpress.finalassesment.models.Product;
import ug.autoexpress.finalassesment.models.SaleItem;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import ug.autoexpress.finalassesment.database.DatabaseConnection;

public class DeferredSaleService {
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final ProductDAO productDAO = new ProductDAO();

    public Customer selectCustomer(Scanner scanner) throws SQLException {

        List<Customer> customers = customerDAO.getAllCustomers();

        System.out.println("\n===== SELECT CUSTOMER =====");

        for (Customer customer : customers) {
            System.out.println(
                    "ID: " + customer.getCustomerId()
                            + " | Name: " + customer.getFirstName()
                            + " " + customer.getLastname()
            );
        }

        System.out.print("\nEnter Customer ID: ");
        int customerId = scanner.nextInt();

        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }

        System.out.println("Customer not found!");
        return null;
    }
    public List<SaleItem> selectProducts(Scanner scanner) throws SQLException {

        List<SaleItem> selectedItems = new ArrayList<>();

        List<Product> products = productDAO.getAllProducts();

        while (true) {

            System.out.println("\n===== AVAILABLE PRODUCTS =====");

            for (Product product : products) {
                System.out.println(
                        "ID: " + product.getProductId()
                                + " | Name: " + product.getName()
                                + " | Price: UGX " + product.getUnitPrice()
                                + " | Stock: " + product.getQuantity()
                );
            }

            System.out.print("\nEnter Product ID (0 to finish): ");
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
                System.out.println("Product not found!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            if (quantity <= 0 || quantity > selectedProduct.getQuantity()) {
                System.out.println("Invalid quantity or insufficient stock!");
                continue;
            }

            SaleItem item = new SaleItem(
                    0,
                    0,
                    productId,
                    quantity,
                    selectedProduct.getUnitPrice()
            );

            selectedItems.add(item);

            System.out.println("Product added successfully!");
        }

        return selectedItems;
    }
    private BigDecimal calculateSubtotal(SaleItem item) {

        return item.getUnitPrice().multiply(
                BigDecimal.valueOf(item.getQuantity())
        );
    }
    private BigDecimal calculateTotal(List<SaleItem> items) {

        BigDecimal total = BigDecimal.ZERO;

        for (SaleItem item : items) {
            total = total.add(calculateSubtotal(item));
        }

        return total;
    }
    private void displaySaleSummary(
            Customer customer,
            List<SaleItem> items,
            BigDecimal total) {

        System.out.println("\n========== DEFERRED SALE SUMMARY ==========");

        System.out.println("Customer ID: " + customer.getCustomerId());
        System.out.println("Customer: " + customer.getFirstName()
                + " " + customer.getLastname());

        System.out.println("-------------------------------------------");

        for (SaleItem item : items) {

            BigDecimal subtotal = calculateSubtotal(item);

            System.out.println("Product ID: " + item.getProductId());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.println("Unit Price: UGX " + item.getUnitPrice());
            System.out.println("Subtotal: UGX " + subtotal);

            System.out.println("-------------------------------------------");
        }

        System.out.println("TOTAL AMOUNT: UGX " + total);

        System.out.println("===========================================");
    }
    private BigDecimal enterDeposit(Scanner scanner, BigDecimal total) {

        BigDecimal deposit;

        while (true) {

            System.out.print("\nEnter initial deposit (UGX): ");
            deposit = scanner.nextBigDecimal();

            if (deposit.compareTo(BigDecimal.ZERO) < 0) {
                System.out.println("Deposit cannot be negative!");
            }
            else if (deposit.compareTo(total) > 0) {
                System.out.println("Deposit cannot exceed the total amount!");
            }
            else {
                break;
            }
        }

        return deposit;
    }
    private BigDecimal calculateBalance(
            BigDecimal total,
            BigDecimal deposit) {

        return total.subtract(deposit);
    }
    private void displayPaymentSummary(
            BigDecimal total,
            BigDecimal deposit,
            BigDecimal balance) {

        System.out.println("\n========== PAYMENT SUMMARY ==========");

        System.out.println("Total Amount: UGX " + total);
        System.out.println("Initial Deposit: UGX " + deposit);
        System.out.println("Remaining Balance: UGX " + balance);

        if (balance.compareTo(BigDecimal.ZERO) == 0) {
            System.out.println("Payment Status: FULLY PAID");
        } else if (deposit.compareTo(BigDecimal.ZERO) == 0) {
            System.out.println("Payment Status: UNPAID");
        } else {
            System.out.println("Payment Status: PARTIALLY PAID");
        }

        System.out.println("=====================================");
    }
    private boolean confirmSale(Scanner scanner) {

        System.out.println("\nDo you want to confirm this deferred sale?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        return choice == 1;
    }
    private boolean processDeferredSale(
            Customer customer,
            List<SaleItem> items,
            BigDecimal total,
            BigDecimal deposit) {

        String saleSQL = """
            INSERT INTO sales
            (customer_id, sale_date, total_amount, sale_type)
            VALUES (?, ?, ?, ?)
            """;

        String stockSQL = """
            UPDATE products
            SET quantity = quantity - ?
            WHERE product_id = ? AND quantity >= ?
            """;

        String itemSQL = """
            INSERT INTO sale_items
            (sale_id, product_id, quantity, unit_price)
            VALUES (?, ?, ?, ?)
            """;

        String paymentSQL = """
            INSERT INTO payments
            (sale_id, amount_paid, payment_method)
            VALUES (?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int saleId;

                // 1. Save the sale
                try (PreparedStatement statement =
                             connection.prepareStatement(
                                     saleSQL, Statement.RETURN_GENERATED_KEYS)) {

                    statement.setInt(1, customer.getCustomerId());
                    statement.setTimestamp(2,
                            java.sql.Timestamp.valueOf(LocalDateTime.now()));
                    statement.setBigDecimal(3, total);
                    statement.setString(4, "DEFERRED");

                    statement.executeUpdate();

                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Could not generate sale ID.");
                        }

                        saleId = keys.getInt(1);
                    }
                }

                // 2. Reduce stock and save sale items
                for (SaleItem item : items) {

                    try (PreparedStatement stockStatement =
                                 connection.prepareStatement(stockSQL)) {

                        stockStatement.setInt(1, item.getQuantity());
                        stockStatement.setInt(2, item.getProductId());
                        stockStatement.setInt(3, item.getQuantity());

                        if (stockStatement.executeUpdate() == 0) {
                            throw new SQLException(
                                    "Insufficient stock for product ID: "
                                            + item.getProductId());
                        }
                    }

                    try (PreparedStatement itemStatement =
                                 connection.prepareStatement(itemSQL)) {

                        itemStatement.setInt(1, saleId);
                        itemStatement.setInt(2, item.getProductId());
                        itemStatement.setInt(3, item.getQuantity());
                        itemStatement.setBigDecimal(4, item.getUnitPrice());

                        itemStatement.executeUpdate();
                    }
                }

                // 3. Record deposit only when it is greater than zero
                if (deposit.compareTo(BigDecimal.ZERO) > 0) {

                    try (PreparedStatement paymentStatement =
                                 connection.prepareStatement(paymentSQL)) {

                        paymentStatement.setInt(1, saleId);
                        paymentStatement.setBigDecimal(2, deposit);
                        paymentStatement.setString(3, "Cash");

                        paymentStatement.executeUpdate();
                    }
                }

                // 4. Commit transaction
                connection.commit();

                System.out.println("\nDeferred sale saved successfully!");
                System.out.println("Sale ID: " + saleId);

                return true;

            } catch (SQLException e) {

                connection.rollback();
                System.out.println("Deferred sale failed: " + e.getMessage());

                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }
    public void makeDeferredSale(Scanner scanner) throws SQLException {

        System.out.println("\n========== DEFERRED SALE ==========");

        // 1. Select customer
        Customer customer = selectCustomer(scanner);

        if (customer == null) {
            System.out.println("Deferred sale cancelled.");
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

        // 4. Display sale summary
        displaySaleSummary(customer, items, total);

        // 5. Enter initial deposit
        BigDecimal deposit = enterDeposit(scanner, total);

        // 6. Calculate remaining balance
        BigDecimal balance = calculateBalance(total, deposit);

        // 7. Display payment summary
        displayPaymentSummary(total, deposit, balance);

        // 8. Confirm sale
        if (!confirmSale(scanner)) {
            System.out.println("Deferred sale cancelled.");
            return;
        }

        // 9. Save transaction
        processDeferredSale(customer, items, total, deposit);
    }
}
