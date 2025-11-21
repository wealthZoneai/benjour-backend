package com.wzgai.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wzgai.Entity.DeliveryBoyLeave;

public interface DeliveryBoyLeaveRepository extends JpaRepository<DeliveryBoyLeave, Long> {

	List<DeliveryBoyLeave> findByDeliveryBoy_Id(Long deliveryBoyId);
}
