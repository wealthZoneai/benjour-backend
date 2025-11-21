package com.wzgai.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wzgai.Entity.DeliveryBoy;

public interface DeliveryBoyRepository extends JpaRepository<DeliveryBoy, Long> {
    Optional<DeliveryBoy> findByEmail(String email);
    
    
}

