package com.bpce.democlient.repository;

import com.bpce.democlient.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    // Custom query methods can be added here if needed
}
