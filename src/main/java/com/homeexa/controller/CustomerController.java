package com.homeexa.controller;

import com.homeexa.model.*;
import com.homeexa.repository.*;
import com.homeexa.service.CurrentUserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller

@RequestMapping("/customer")
public class CustomerController {
    private final CurrentUserService current;
    private final BookingRepository bookings;
    private final UserRepository users;
    private final ReviewRepository reviews;

    public CustomerController(
            CurrentUserService c,
            BookingRepository b,
            UserRepository u,
            ReviewRepository r
    ) {
        current = c;
        bookings = b;
        users = u;
        reviews = r;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model m) {
        m.addAttribute("bookings", bookings.findByCustomerIdOrderByCreatedAtDesc(current.get().getId()));
        return "customer-dashboard";
    }

    @GetMapping("/profile")
    public String profile(Model m) {
        m.addAttribute("user", current.get());
        return "profile";
    }

    @PostMapping("/profile")
    public String update(@ModelAttribute AppUser form, RedirectAttributes ra) {
        AppUser u = current.get();
        u.setFullName(form.getFullName());
        u.setPhone(form.getPhone());
        u.setAddress(form.getAddress());
        u.setCity(form.getCity());
        u.setZipCode(form.getZipCode());
        users.save(u);
        ra.addFlashAttribute("success", "Profile updated.");
        return "redirect:/customer/profile";
    }

    @GetMapping("/review/{id}")
    public String review(@PathVariable Long id, Model m) {
        Booking b = bookings.findById(id).orElseThrow();
        if (!b.getCustomer().getId().equals(current.get().getId()) || b.getStatus() != BookingStatus.COMPLETED)throw new IllegalArgumentException("Review not available");
        Review r = new Review();
        r.setBooking(b);
        m.addAttribute("review", r);
        m.addAttribute("booking", b);
        return "review";
    }

    @PostMapping("/review")
    public String saveReview(
            @RequestParam Long bookingId,
            @RequestParam int rating,
            @RequestParam(required = false) String comment,
            RedirectAttributes ra
    ) {
        Booking b = bookings.findById(bookingId).orElseThrow();
        if (!b.getCustomer().getId().equals(current.get().getId()) || b.getStatus() != BookingStatus.COMPLETED)throw new IllegalArgumentException("Review not allowed");
        if (reviews.existsByBookingId(bookingId)) {
            ra.addFlashAttribute("success", "You have already reviewed this booking.");
            return "redirect:/customer/dashboard";
        }
        if (rating<1 || rating>5)throw new IllegalArgumentException("Rating must be 1-5");
        Review r = new Review();
        r.setBooking(b);
        r.setCustomer(current.get());
        r.setService(b.getService());
        r.setRating(rating);
        r.setComment(comment);
        reviews.save(r);
        ra.addFlashAttribute("success", "Thank you for your feedback!");
        return "redirect:/customer/dashboard";
    }
}
