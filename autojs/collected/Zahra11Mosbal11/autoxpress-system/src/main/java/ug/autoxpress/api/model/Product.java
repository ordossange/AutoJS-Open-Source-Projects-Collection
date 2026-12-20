package ug.autoxpress.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Table "product": a tire OR a spare part.
 * Tire columns (brand, size, tireCondition) are filled only for tires;
 * spare-part columns (partNumber, compatibleMake, originCountry) only for spare parts.
 * The stock is changed only by imports (+), sales (-) and cancelled sales (+).
 */
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 30)
    private String sku;

    @NotBlank @Size(max = 150)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ProductType productType;

    @NotNull @Positive @Digits(integer = 14, fraction = 0)
    private BigDecimal resalePrice;

    private int quantityInStock;

    // tire columns
    @Size(max = 60)
    private String brand;
    @Size(max = 20)
    private String size;
    @Pattern(regexp = "NEW|USED")
    private String tireCondition;

    // spare-part columns
    @Size(max = 40)
    private String partNumber;
    @Size(max = 60)
    private String compatibleMake;
    @Size(max = 60)
    private String originCountry;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public ProductType getProductType() { return productType; }
    public void setProductType(ProductType productType) { this.productType = productType; }
    public BigDecimal getResalePrice() { return resalePrice; }
    public void setResalePrice(BigDecimal resalePrice) { this.resalePrice = resalePrice; }
    public int getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(int quantityInStock) { this.quantityInStock = quantityInStock; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getTireCondition() { return tireCondition; }
    public void setTireCondition(String tireCondition) { this.tireCondition = tireCondition; }
    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }
    public String getCompatibleMake() { return compatibleMake; }
    public void setCompatibleMake(String compatibleMake) { this.compatibleMake = compatibleMake; }
    public String getOriginCountry() { return originCountry; }
    public void setOriginCountry(String originCountry) { this.originCountry = originCountry; }
}
