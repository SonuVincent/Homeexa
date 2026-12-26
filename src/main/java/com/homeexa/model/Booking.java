package com.homeexa.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private AppUser customer;
    @ManyToOne(optional = false)
    private HomeService service;
    @ManyToOne(optional = false)
    private AppUser provider;
    private LocalDate serviceDate;
    private LocalTime serviceTime;
    private String serviceAddress;
    private String zipCode;
    @Column(length = 1000)
    private String customerNote;
    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.PENDING;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.UNPAID;
    private BigDecimal amount;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public AppUser getCustomer() {
        return customer;
    }

    public void setCustomer(AppUser v) {
        customer = v;
    }

    public HomeService getService() {
        return service;
    }

    public void setService(HomeService v) {
        service = v;
    }

    public AppUser getProvider() {
        return provider;
    }

    public void setProvider(AppUser v) {
        provider = v;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate v) {
        serviceDate = v;
    }

    public LocalTime getServiceTime() {
        return serviceTime;
    }

    public void setServiceTime(LocalTime v) {
        serviceTime = v;
    }

    public String getServiceAddress() {
        return serviceAddress;
    }

    public void setServiceAddress(String v) {
        serviceAddress = v;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String v) {
        zipCode = v;
    }

    public String getCustomerNote() {
        return customerNote;
    }

    public void setCustomerNote(String v) {
        customerNote = v;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus v) {
        status = v;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod v) {
        paymentMethod = v;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus v) {
        paymentStatus = v;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal v) {
        amount = v;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
