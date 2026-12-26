package com.homeexa.controller;

import com.homeexa.model.*;
import com.homeexa.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository u, PasswordEncoder e) {
        users = u;
        encoder = e;
    }

    @GetMapping("/register")
    public String register(Model m) {
        m.addAttribute("user", new AppUser());
        return "register";
    }

    @PostMapping("/register")
    public String save(
            @Valid @ModelAttribute("user") AppUser user,
            BindingResult result,
            @RequestParam(defaultValue = "CUSTOMER") String accountType,
            RedirectAttributes ra
    ) {
        if (user.getEmail() != null && users.findByEmail(user.getEmail()).isPresent()) {
            result.rejectValue("email", "duplicate", "Email already registered");
        }
        if (result.hasErrors()) {
            return "register";
        }
        user.setEnabled(true);
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("PROVIDER".equals(accountType)?Role.PROVIDER:Role.CUSTOMER);
        users.save(user);
        ra.addFlashAttribute("success", "Account created. Please sign in.");
        return "redirect:/login";
    }
}
