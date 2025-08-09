package com.project.clientManagement.controller;

import com.project.clientManagement.model.Client;
import com.project.clientManagement.service.ClientService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid; // <-- Add this important import
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService svc;
    public ClientController(ClientService svc) { this.svc = svc; }

    // --- Basic CRUD Endpoints ---
    @PostMapping
    public Client create(@Valid @RequestBody Client c) { // <-- THIS @Valid ANNOTATION IS THE FIX
        return svc.add(c);
    }

    @GetMapping
    public List<Client> findAll() { return svc.list(); }

    @GetMapping("/{id}")
    public Client findOne(@PathVariable Long id) { return svc.get(id); }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) { svc.delete(id); }

    // --- Advanced Analytics Endpoints ---
    @GetMapping("/analytics/oracle-top/{limit}")
    public List<Client> getTopOracleClients(@PathVariable int limit) {
        return svc.getTopOracleClients(limit);
    }

    @GetMapping("/analytics/industries")
    public Map<String, Long> getIndustryStats() {
        return svc.getIndustryDistribution();
    }
}
