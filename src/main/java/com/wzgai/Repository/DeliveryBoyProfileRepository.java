// DeliveryBoyProfileRepository.java
package com.wzgai.Repository;

import com.wzgai.Entity.DeliveryBoyProfile;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryBoyProfileRepository extends JpaRepository<DeliveryBoyProfile, Long> {
    boolean existsByPrimaryMobileAndDeliveryBoyIdNot(String primaryMobile, Long deliveryBoyId);

	List<DeliveryBoyProfile> findByActiveStatusTrue();
}