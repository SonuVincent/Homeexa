package com.homeexa.controller;

import com.homeexa.repository.*;
import com.homeexa.model.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
public class HomeController {
    private final CategoryRepository categories;
    private final ServiceRepository services;

    public HomeController(CategoryRepository c, ServiceRepository s) {
        categories = c;
        services = s;
    }

    @GetMapping("/")
    public String home(Model m) {
        m.addAttribute("categories", categories.findAll());
        m.addAttribute("services", services.findByActiveTrue());
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/access-denied")
    public String denied() {
        return "access-denied";
    }

    @GetMapping("/services")
    public String browse(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long category,
            @RequestParam(required = false) String zip,
            Model m
    ) {
        var list = category == null?services.findByActiveTrue():services.findByActiveTrueAndCategoryId(category);
        if (q != null && !q.isBlank())list = list.stream().filter(s -> s.getName().toLowerCase().contains(q.toLowerCase()) || (s.getDescription() != null && s.getDescription().toLowerCase().contains(q.toLowerCase()))).toList();
        if (zip != null && !zip.isBlank())list = list.stream().filter(s -> s.getServiceZipCodes() == null || s.getServiceZipCodes().isBlank() || Arrays.asList(s.getServiceZipCodes().split(",\\s*")).contains(zip)).toList();
        m.addAttribute("services", list);
        m.addAttribute("categories", categories.findAll());
        m.addAttribute("q", q);
        m.addAttribute("zip", zip);
        m.addAttribute("selectedCategory", category);
        return "services";
    }

    @GetMapping("/services/{id}")
    public String detail(@PathVariable Long id, Model m) {
        m.addAttribute("service", services.findById(id).filter(HomeService::isActive).orElseThrow());
        return "service-detail";
    }

    @GetMapping("/dashboard")
    public String dashboard(org.springframework.security.core.Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) return "redirect:/admin/dashboard";
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_PROVIDER"))) return "redirect:/provider/dashboard";
        return "redirect:/customer/dashboard";
    }
}
