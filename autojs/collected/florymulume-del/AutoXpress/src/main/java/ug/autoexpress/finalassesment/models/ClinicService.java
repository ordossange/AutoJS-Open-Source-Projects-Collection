package ug.autoexpress.finalassesment.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ClinicService {

    private int serviceId;
    private String serviceName;
    private String description;
    private BigDecimal servicePrice;
    private LocalDateTime createdAt;


    public ClinicService(int serviceId,
                         String serviceName,
                         String description,
                         BigDecimal servicePrice,
                         LocalDateTime createdAt) {

        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.description = description;
        this.servicePrice = servicePrice;
        this.createdAt = createdAt;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getServicePrice() {
        return servicePrice;
    }

    public void setServicePrice(BigDecimal servicePrice) {
        this.servicePrice = servicePrice;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}