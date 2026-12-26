package com.homeexa.config;

import com.homeexa.model.AppUser;
import com.homeexa.model.Role;
import com.homeexa.model.ServiceCategory;
import com.homeexa.repository.CategoryRepository;
import com.homeexa.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;
import java.util.stream.Collectors;

@Configuration
public class DataInitializer {

    // Admin credentials from application.properties
    @Value("${homeexa.admin.email}")
    private String adminEmail;

    @Value("${homeexa.admin.password}")
    private String adminPassword;

    @Bean
    public CommandLineRunner seed(
            CategoryRepository categories,
            UserRepository users,
            PasswordEncoder encoder) {

        return args -> {

            // ==========================================
            // Initialize Admin Account
            // ==========================================

            if (adminEmail != null
                    && !adminEmail.isBlank()
                    && adminPassword != null
                    && !adminPassword.isBlank()
                    && users.findByEmail(adminEmail).isEmpty()) {

                AppUser admin = new AppUser();

                admin.setFullName("Homeexa Admin");
                admin.setEmail(adminEmail);
                admin.setPassword(encoder.encode(adminPassword));
                admin.setRole(Role.ADMIN);

                users.save(admin);

                System.out.println(
                        "Admin account created successfully.");

                System.out.println(
                        "Admin Email: " + adminEmail);

            } else {

                System.out.println(
                        "Admin account already exists or credentials are missing.");
            }

            // ==========================================
            // Initialize Service Categories
            // ==========================================

            String[][] data = {

                {
                    "Electrical Services",
                    "Wiring, switches, lighting and repairs",
                    "⚡"
                },
                {
                    "Plumbing Services",
                    "Leaks, taps, pipes and bathroom repairs",
                    "🔧"
                },
                {
                    "Cleaning Services",
                    "Deep cleaning and regular home cleaning",
                    "🧹"
                },
                {
                    "AC and Appliances Services",
                    "AC installation, repair and maintenance",
                    "❄️"
                },
                {
                    "Carpentry Services",
                    "Furniture repair, fitting and woodwork",
                    "🪚"
                },
                {
                    "Painting Services",
                    "Interior and exterior painting",
                    "🎨"
                },
                {
                    "Pest Control Services",
                    "Safe pest inspection and treatment",
                    "🐜"
                },
                {
                    "Home Interior and Decoration",
                    "Interior styling and decor installation",
                    "🛋️"
                },
                {
                    "Home Security Services",
                    "CCTV, locks and security systems",
                    "🔒"
                },
                {
                    "Gardening and Outdoor Services",
                    "Lawn, garden and outdoor maintenance",
                    "🌿"
                },
                {
                    "Home Assistance Services",
                    "Household help and general assistance",
                    "🏠"
                },
                {
                    "Moving and Relocation Services",
                    "Packing, loading and relocation support",
                    "📦"
                }
            };

            // ==========================================
            // Fetch Existing Service Categories
            // ==========================================

            Set<String> existingCategories =
                    categories.findAll()
                            .stream()
                            .map(ServiceCategory::getName)
                            .collect(Collectors.toSet());

            // ==========================================
            // Insert New Service Categories
            // ==========================================

            for (String[] item : data) {

                if (!existingCategories.contains(item[0])) {

                    ServiceCategory category =
                            new ServiceCategory();

                    category.setName(item[0]);
                    category.setDescription(item[1]);
                    category.setIcon(item[2]);

                    categories.save(category);

                    existingCategories.add(item[0]);

                    System.out.println(
                            "Category created: " + item[0]);
                }
            }

            // ==========================================
            // Initialization Completed
            // ==========================================

            System.out.println(
                    "Homeexa data initialization completed.");
        };
    }
}