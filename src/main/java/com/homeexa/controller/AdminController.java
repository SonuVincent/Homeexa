package com.homeexa.controller;

import com.homeexa.model.*;
import com.homeexa.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller

@RequestMapping("/admin")
public class AdminController {
    private final UserRepository users;
    private final ServiceRepository services;
    private final BookingRepository bookings;
    private final CategoryRepository categories;

    public AdminController(UserRepository u, ServiceRepository s, BookingRepository b, CategoryRepository c) {
        users = u;
        services = s;
        bookings = b;
        categories = c;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model m) {
        m.addAttribute("customers", users.countByRole(Role.CUSTOMER));
        m.addAttribute("providers", users.countByRole(Role.PROVIDER));
        m.addAttribute("serviceCount", services.count());
        m.addAttribute("bookingCount", bookings.count());
        m.addAttribute("pendingCount", bookings.countByStatus(BookingStatus.PENDING));
        m.addAttribute("users", users.findAll());
        m.addAttribute("services", services.findAll());
        m.addAttribute("bookings", bookings.findAll());
        m.addAttribute("categories", categories.findAll());
        return "admin-dashboard";
    }

    @PostMapping("/services/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        HomeService s = services.findById(id).orElseThrow();
        s.setActive(!s.isActive());
        services.save(s);
        return "redirect:/admin/dashboard";
    }
}
