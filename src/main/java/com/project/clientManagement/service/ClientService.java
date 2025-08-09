package com.project.clientManagement.service;
import org.springframework.data.domain.Sort;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.List;



import com.project.clientManagement.model.Client;
import com.project.clientManagement.repository.ClientRepository;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

@Service
@Transactional
public class ClientService {
   
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public Client add(Client c) {
        if (repo.existsByName(c.getName()))
            throw new IllegalArgumentException("Client already exists");
        return repo.save(c);
    }

    public List<Client> list()      { return repo.findAll(); }
    public Client get(Long id)      { return repo.findById(id).orElseThrow(); }
    public void delete(Long id)     { repo.deleteById(id); }
    
    
    public List<Client> getTopClientsByRevenue(int limit) {
        return repo.findAll(Sort.by(Sort.Direction.DESC, "revenue"))
                  .stream()
                  .limit(limit)
                  .collect(Collectors.toList());
    }
    
    public Map<String, Long> getIndustryDistribution() {
        return repo.findAll().stream()
                  .collect(Collectors.groupingBy(
                      Client::getIndustry, 
                      Collectors.counting()));
    }
    
    public Double getTotalRevenue() {
        return repo.findAll().stream()
                  .mapToDouble(Client::getRevenue)
                  .sum();
    }
 // ... inside ClientService class
    public List<Client> getTopOracleClients(int limit) {
        return repo.findTopNClientsByRevenue(limit);
    }

}

