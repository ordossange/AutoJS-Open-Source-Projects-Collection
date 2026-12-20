package ug.autoxpress.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CustomerType customerType;

    @Column(nullable = false, length = 120)
    private String fullName;

    @Column(nullable = false, unique = true, length = 25)
    private String phone;

    @Column(length = 120)
    private String email;

    @Column(nullable = false)
    private int creditDays;

    protected Customer() {
    }

    public Customer(CustomerType customerType, String fullName, String phone, String email) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name is required");
        }
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone is required");
        }

        this.customerType = Objects.requireNonNull(customerType, "Customer type is required");
        this.fullName = fullName.trim();
        this.phone = normalizePhone(phone);
        this.email = email;
        this.creditDays = defaultCreditDays(customerType);
    }

    public static int defaultCreditDays(CustomerType type) {
        return switch (type) {
            case INDIVIDUAL -> 0;
            case ORGANIZATION -> 30;
            case NGO -> 45;
            case GOVERNMENT -> 60;
        };
    }

    public static String normalizePhone(String rawPhone) {
        String cleaned = rawPhone.trim().replace(" ", "").replace("-", "");
        if (cleaned.startsWith("0") && cleaned.length() == 10) {
            return "+256" + cleaned.substring(1);
        }
        return cleaned;
    }

    public Long getId() {
        return id;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public int getCreditDays() {
        return creditDays;
    }
}
