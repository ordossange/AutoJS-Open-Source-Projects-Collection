package ug.autoexpress.finalassesment.models.Reports;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class SalesReport {

    private int saleId;
    private String customerName;
    private String employeeName;
    private String role;
    private String productName;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
    private BigDecimal totalAmount;
    private String saleType;
    private Timestamp saleDate;

    public SalesReport(
            int saleId,
            String customerName,
            String employeeName,
            String role,
            String productName,
            int quantity,
            BigDecimal unitPrice,
            BigDecimal subtotal,
            BigDecimal totalAmount,
            String saleType,
            Timestamp saleDate) {

        this.saleId = saleId;
        this.customerName = customerName;
        this.employeeName = employeeName;
        this.role = role;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = subtotal;
        this.totalAmount = totalAmount;
        this.saleType = saleType;
        this.saleDate = saleDate;
    }
    public int getSaleId() {
        return saleId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getRole() {
        return role;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getSaleType() {
        return saleType;
    }

    public Timestamp getSaleDate() {
        return saleDate;
    }
}