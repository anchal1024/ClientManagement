package com.project.clientManagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Client name cannot be blank")
    @Size(min = 2, max = 100, message = "Client name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Industry cannot be blank")
    private String industry;

    @NotNull(message = "Revenue cannot be null")
    @Positive(message = "Revenue must be a positive number")
    private Double revenue;

    // THIS IS THE FIX - THE CONSTRUCTOR YOUR APPLICATION NEEDS
    public Client(String name, String industry, Double revenue) {
        this.name = name;
        this.industry = industry;
        this.revenue = revenue;
    }

    // Default constructor (required by JPA)
    public Client() {}

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public Double getRevenue() { return revenue; }
    public void setRevenue(Double revenue) { this.revenue = revenue; }
}
