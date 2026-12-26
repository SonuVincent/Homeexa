package com.homeexa.controller;

import com.homeexa.model.*;
import com.homeexa.repository.*;
import com.homeexa.service.CurrentUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;

@Controller

@RequestMapping("/provider")
public class ProviderController {
    private final CurrentUserService current;
    private final BookingRepository bookings;
    private final ServiceRepository services;
    private final CategoryRepository categories;

    public ProviderController(
            CurrentUserService c,
            BookingRepository b,
            ServiceRepository s,
            CategoryRepository ca
    ) {
        current = c;
        bookings = b;
        services = s;
        categories = ca;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model m) {
        m.addAttribute("bookings", bookings.findByProviderIdOrderByCreatedAtDesc(current.get().getId()));
        m.addAttribute("services", services.findByProviderId(current.get().getId()));
        return "provider-dashboard";
    }

    @GetMapping("/services/new")
    public String newService(Model m) {
        m.addAttribute("categories", categories.findAll());
        m.addAttribute("service", new HomeService());
        return "provider-service-form";
    }

    @PostMapping("/services")
    public String save(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam BigDecimal basePrice,
            @RequestParam Long categoryId,
            @RequestParam(required = false) String serviceZipCodes,
            RedirectAttributes ra
    ) {
        if (name.isBlank() || description.isBlank() || basePrice.signum() < 0) {
            throw new IllegalArgumentException("Provide a name, description and non-negative price");
        }
        HomeService s = new HomeService();
        s.setName(name);
        s.setDescription(description);
        s.setBasePrice(basePrice);
        s.setCategory(categories.findById(categoryId).orElseThrow());
        s.setProvider(current.get());
        s.setServiceZipCodes(serviceZipCodes);
        services.save(s);
        ra.addFlashAttribute("success", "Your service listing was created.");
        return "redirect:/provider/dashboard";
    }

    @PostMapping("/bookings/{id}/status")
    public String status(@PathVariable Long id, @RequestParam BookingStatus status, RedirectAttributes ra) {
        Booking b = bookings.findById(id).orElseThrow();
        if (!b.getProvider().getId().equals(current.get().getId()))throw new IllegalArgumentException("Not your booking");
        if (status != BookingStatus.ACCEPTED && status != BookingStatus.REJECTED && status != BookingStatus.COMPLETED)throw new IllegalArgumentException("Invalid status transition");
        if (!((b.getStatus() == BookingStatus.PENDING && (status == BookingStatus.ACCEPTED || status == BookingStatus.REJECTED))
 || (b.getStatus() == BookingStatus.ACCEPTED && status == BookingStatus.COMPLETED))) {
            throw new IllegalArgumentException("Invalid booking status transition");
        }
        b.setStatus(status);
        bookings.save(b);
        ra.addFlashAttribute("success", "Booking status updated.");
        return "redirect:/provider/dashboard";
    }
}
