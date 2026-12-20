package com.autoxpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "tire_services")
public class TireService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "service_id")
    private Integer serviceId;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @NotBlank(message = "Service description is required")
    @Column(name = "service_description", nullable = false)
    private String serviceDescription;

    @PastOrPresent(message = "Service date cannot be in the future")
    @Column(name = "service_date", nullable = false)
    private LocalDate serviceDate;

    @DecimalMin(value = "0.01", message = "Service cost must be greater than zero")
    @Column(name = "service_cost", nullable = false, precision = 12, scale = 2)
    private BigDecimal serviceCost;

    public TireService() {
    }

    public TireService( Customer customer, Product product, Employee employee,
                       String serviceDescription, LocalDate serviceDate,
                       BigDecimal serviceCost) {
        this.customer = customer;
        this.product = product;
        this.employee = employee;
        this.serviceDescription = serviceDescription;
        this.serviceDate = serviceDate;
        this.serviceCost = serviceCost;

    }

    public Integer getServiceId() {
        return serviceId;
    }

    public void setServiceId(Integer serviceId) {
        this.serviceId = serviceId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public BigDecimal getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(BigDecimal serviceCost) {
        this.serviceCost = serviceCost;
    }
}
