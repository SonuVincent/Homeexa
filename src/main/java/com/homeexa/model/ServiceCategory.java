package com.homeexa.model;

import jakarta.persistence.*;

@Entity
public class ServiceCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    private String description;
    private String icon;

    public ServiceCategory() {
    }

    public ServiceCategory(String n, String d, String i) {
        name = n;
        description = d;
        icon = i;
    }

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

    public String getIcon() {
        return icon;
    }

    public void setIcon(String v) {
        icon = v;
    }

    // Presentation-only stock photo URL; not stored in the database.
    @Transient
    public String getImageUrl() {
        if (name == null) return "/images/fallback.svg";
        return switch (name) {
            case "Electrical Services" -> "https://images.unsplash.com/photo-1621905251189-08b45d6a269e?w=640&q=80&fit=crop";
            case "Plumbing Services" -> "https://images.unsplash.com/photo-1607472586893-edb57bdc0e39?w=640&q=80&fit=crop";
            case "Cleaning Services" -> "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=640&q=80&fit=crop";
            case "AC and Appliances Services" -> "https://images.unsplash.com/photo-1621905252507-b35492cc74b4?w=640&q=80&fit=crop";
            case "Carpentry Services" -> "https://images.unsplash.com/photo-1504148455328-c376907d081c?w=640&q=80&fit=crop";
            case "Painting Services" -> "https://images.unsplash.com/photo-1562259949-e8e7689d7828?w=640&q=80&fit=crop";
            case "Pest Control Services" -> "https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=640&q=80&fit=crop";
            case "Home Interior and Decoration" -> "https://images.unsplash.com/photo-1600210492486-724fe5c67fb0?w=640&q=80&fit=crop";
            case "Home Security Services" -> "https://images.unsplash.com/photo-1558002038-1055907df827?w=640&q=80&fit=crop";
            case "Gardening and Outdoor Services" -> "https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=640&q=80&fit=crop";
            case "Home Assistance Services" -> "https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=640&q=80&fit=crop";
            case "Moving and Relocation Services" -> "https://images.unsplash.com/photo-1600518464441-9154a4dea21b?w=640&q=80&fit=crop";
            default -> "/images/fallback.svg";
        };
    }
}
