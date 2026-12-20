package ug.autoxpress.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "sales")
public class Sale {

    public static final BigDecimal VAT_RATE = new BigDecimal("0.18");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentType paymentType;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal subtotal = BigDecimal.ZERO;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal vatAmount = BigDecimal.ZERO;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal totalAmount = BigDecimal.ZERO;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal amountPaid = BigDecimal.ZERO;

    private LocalDate dueDate;

    @Column(nullable = false)
    private LocalDateTime soldAt;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SaleItem> items = new ArrayList<>();

    protected Sale() {
    }

    public Sale(Customer customer, PaymentType paymentType, BigDecimal depositAmount, LocalDateTime soldAt) {
        this.customer = Objects.requireNonNull(customer, "customer is required");
        this.paymentType = Objects.requireNonNull(paymentType, "paymentType is required");
        this.soldAt = soldAt != null ? soldAt : LocalDateTime.now();

        if (paymentType == PaymentType.DEFERRED) {
            int days = customer.getCreditDays() > 0 ? customer.getCreditDays() : 30;
            this.dueDate = this.soldAt.toLocalDate().plusDays(days);
            this.amountPaid = depositAmount != null ? depositAmount : BigDecimal.ZERO;
        } else {
            this.dueDate = null;
        }
    }

    public void addItem(SaleItem item) {
        Objects.requireNonNull(item, "item is required");
        item.attachToSale(this);
        this.items.add(item);
        recalculateTotals();
    }

    private void recalculateTotals() {
        this.subtotal = items.stream()
                .map(SaleItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        this.vatAmount = this.subtotal.multiply(VAT_RATE).setScale(0, RoundingMode.HALF_UP);
        this.totalAmount = this.subtotal.add(this.vatAmount);

        if (this.paymentType == PaymentType.CASH) {
            this.amountPaid = this.totalAmount;
        } else if (this.amountPaid.compareTo(this.totalAmount) > 0) {
            this.amountPaid = this.totalAmount;
        }
    }

    public void recordDeferredPayment(BigDecimal payment) {
        if (payment == null || payment.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment must be positive");
        }
        BigDecimal remaining = balance();
        if (payment.compareTo(remaining) > 0) {
            throw new IllegalArgumentException("Payment exceeds outstanding balance of UGX " + remaining);
        }
        this.amountPaid = this.amountPaid.add(payment);
    }

    public BigDecimal balance() {
        return totalAmount.subtract(amountPaid);
    }

    public boolean isOverdue(LocalDate today) {
        return paymentType == PaymentType.DEFERRED
                && balance().signum() > 0
                && dueDate != null
                && dueDate.isBefore(today);
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getVatAmount() {
        return vatAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDateTime getSoldAt() {
        return soldAt;
    }

    public List<SaleItem> getItems() {
        return Collections.unmodifiableList(items);
    }
}
