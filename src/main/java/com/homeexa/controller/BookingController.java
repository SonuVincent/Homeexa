package com.homeexa.controller;

import com.homeexa.model.*;
import com.homeexa.repository.*;
import com.homeexa.service.CurrentUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.*;
import org.springframework.format.annotation.DateTimeFormat;

@Controller

@RequestMapping("/bookings")
public class BookingController {
    private final ServiceRepository services;
    private final BookingRepository bookings;
    private final CurrentUserService current;

    public BookingController(ServiceRepository s, BookingRepository b, CurrentUserService c) {
        services = s;
        bookings = b;
        current = c;
    }

    @GetMapping("/new/{serviceId}")
    public String form(@PathVariable Long serviceId, Model m) {
        m.addAttribute("service", services.findById(serviceId).filter(HomeService::isActive).orElseThrow());
        m.addAttribute("booking", new Booking());
        return "booking-form";
    }

    @PostMapping("/create")
    public String create(
            @RequestParam Long serviceId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate serviceDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime serviceTime,
            @RequestParam String serviceAddress,
            @RequestParam String zipCode,
            @RequestParam(required = false) String customerNote,
            @RequestParam PaymentMethod paymentMethod,
            RedirectAttributes ra
    ) {
        AppUser customer = current.get();
        HomeService service = services.findById(serviceId).orElseThrow();
        if (!service.isActive())throw new IllegalArgumentException("Service unavailable");
        if (!LocalDateTime.of(serviceDate, serviceTime).isAfter(LocalDateTime.now()))throw new IllegalArgumentException("Choose a future date");
        if (service.getServiceZipCodes() != null && !service.getServiceZipCodes().isBlank() && !java.util.Arrays.asList(service.getServiceZipCodes().split(",\\s*")).contains(zipCode))throw new IllegalArgumentException("Service is not available in this ZIP code");
        if (serviceAddress.isBlank() || zipCode.isBlank()) {
            throw new IllegalArgumentException("Address and PIN code are required");
        }
        Booking b = new Booking();
        b.setCustomer(customer);
        b.setService(service);
        b.setProvider(service.getProvider());
        b.setServiceDate(serviceDate);
        b.setServiceTime(serviceTime);
        b.setServiceAddress(serviceAddress);
        b.setZipCode(zipCode);
        b.setCustomerNote(customerNote);
        b.setPaymentMethod(paymentMethod);
        b.setPaymentStatus(paymentMethod == PaymentMethod.ONLINE?PaymentStatus.PENDING:PaymentStatus.UNPAID);
        b.setAmount(service.getBasePrice());
        bookings.save(b);
        ra.addFlashAttribute("success", "Booking request submitted. The provider will respond shortly.");
        return "redirect:/customer/dashboard";
    }
}
