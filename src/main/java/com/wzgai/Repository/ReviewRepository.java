package com.wzgai.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wzgai.Entity.Order;
import com.wzgai.Entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    boolean existsByOrder(Order order);
    
    Optional<Review> findByOrderNumber(String orderNumber);  
    
    List<Review> findByMerchant_Id(Long merchantId);
    List<Review> findByDeliveryBoy_Id(Long deliveryBoyId);
}
