package com.wzgai.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wzgai.Entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);
    
    
    
    
}


