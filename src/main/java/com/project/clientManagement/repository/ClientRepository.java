package com.project.clientManagement.repository;

import com.project.clientManagement.model.Client;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClientRepository extends JpaRepository<Client, Long> {

    boolean existsByName(String name);

    // ORACLE-COMPATIBLE NATIVE QUERY
    @Query(value = "SELECT * FROM clients ORDER BY revenue DESC FETCH FIRST ?1 ROWS ONLY",
           nativeQuery = true)
    List<Client> findTopNClientsByRevenue(int limit);
}
