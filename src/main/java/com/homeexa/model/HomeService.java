package com.homeexa.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class HomeService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(length = 1200)
    private String description;
    private BigDecimal basePrice;
    private boolean active = true;
    private String serviceZipCodes;
    @ManyToOne(optional = false)
    private ServiceCategory category;
    @ManyToOne(optional = false)
    private AppUser provider;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String v) {
        name = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal v) {
        basePrice = v;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean v) {
        active = v;
    }

    public String getServiceZipCodes() {
        return serviceZipCodes;
    }

    public void setServiceZipCodes(String v) {
        serviceZipCodes = v;
    }

    public ServiceCategory getCategory() {
        return category;
    }

    public void setCategory(ServiceCategory v) {
        category = v;
    }

    public AppUser getProvider() {
        return provider;
    }

    public void setProvider(AppUser v) {
        provider = v;
    }
}
