package ug.autoxpress.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 40)
    private String sku;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductType productType;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 80)
    private String brand;

    @Column(length = 80)
    private String specification; // e.g., tire size "195/65R15" or part compatibility "Toyota Hilux"

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private Condition itemCondition;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OriginCountry originCountry;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal unitCost;

    @Column(nullable = false, precision = 12, scale = 0)
    private BigDecimal resalePrice;

    @Column(nullable = false)
    private int quantityInStock;

    protected Product() {
    }

    public Product(String sku, ProductType productType, String name, String brand,
                   String specification, Condition itemCondition, OriginCountry originCountry,
                   BigDecimal unitCost, BigDecimal resalePrice, int quantityInStock) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("sku is required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Unit cost cannot be negative");
        }
        if (resalePrice == null || resalePrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Resale price cannot be negative");
        }
        if (quantityInStock < 0) {
            throw new IllegalArgumentException("Quantity in stock cannot be negative");
        }

        this.sku = sku.trim().toUpperCase();
        this.productType = Objects.requireNonNull(productType, "Product type is required");
        this.name = name.trim();
        this.brand = brand;
        this.specification = specification;
        this.itemCondition = Objects.requireNonNull(itemCondition, "Item condition is required");
        this.originCountry = Objects.requireNonNull(originCountry, "Origin country is required");
        this.unitCost = unitCost;
        this.resalePrice = resalePrice;
        this.quantityInStock = quantityInStock;
    }

    public void receive(int quantity, BigDecimal latestUnitCost, BigDecimal latestResalePrice) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Received quantity must be positive");
        }
        this.quantityInStock += quantity;
        if (latestUnitCost != null && latestUnitCost.compareTo(BigDecimal.ZERO) > 0) {
            this.unitCost = latestUnitCost;
        }
        if (latestResalePrice != null && latestResalePrice.compareTo(BigDecimal.ZERO) > 0) {
            this.resalePrice = latestResalePrice;
        }
    }

    public boolean remove(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to remove must be positive");
        }
        if (quantity > this.quantityInStock) {
            return false;
        }
        this.quantityInStock -= quantity;
        return true;
    }

    public BigDecimal stockValueAtResale() {
        return resalePrice.multiply(BigDecimal.valueOf(quantityInStock));
    }

    public Long getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public ProductType getProductType() {
        return productType;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getSpecification() {
        return specification;
    }

    public Condition getItemCondition() {
        return itemCondition;
    }

    public OriginCountry getOriginCountry() {
        return originCountry;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public BigDecimal getResalePrice() {
        return resalePrice;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product other)) return false;
        return Objects.equals(sku, other.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public String toString() {
        return "Product[sku=" + sku + ", name=" + name + ", stock=" + quantityInStock + "]";
    }
}
