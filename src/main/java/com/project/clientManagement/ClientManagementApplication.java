package com.project.clientManagement;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

// CORRECTED IMPORT with capital 'C'
import com.project.clientManagement.model.Client;
import com.project.clientManagement.repository.ClientRepository;

@SpringBootApplication
public class ClientManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientManagementApplication.class, args);
    }

    @Bean
    CommandLineRunner initPwCData(ClientRepository repository) {
        return args -> {
            // CORRECTED CLASS NAME with capital 'C'
            repository.save(new Client("Goldman Sachs", "Investment Banking", 44.6));
            repository.save(new Client("JP Morgan Chase", "Investment Banking", 125.3));
            repository.save(new Client("Microsoft", "Technology", 198.3));
            repository.save(new Client("Apple Inc", "Technology", 365.8));
            repository.save(new Client("Walmart", "Retail", 559.2));
            repository.save(new Client("Amazon", "E-Commerce", 469.8));
            repository.save(new Client("Tesla", "Automotive", 53.8));
            repository.save(new Client("Johnson & Johnson", "Pharmaceuticals", 94.9));

            System.out.println("✅ PwC client portfolio data loaded successfully!");
            System.out.println("📊 Ready for business intelligence analytics!");
        };
    }
}
