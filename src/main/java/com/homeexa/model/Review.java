package com.homeexa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false)
    private Booking booking;
    @ManyToOne(optional = false)
    private AppUser customer;
    @ManyToOne(optional = false)
    private HomeService service;
    @Min(1)
    @Max(5)
    private int rating;
    @Column(length = 1200)
    private String comment;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking v) {
        booking = v;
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

    public int getRating() {
        return rating;
    }

    public void setRating(int v) {
        rating = v;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String v) {
        comment = v;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
