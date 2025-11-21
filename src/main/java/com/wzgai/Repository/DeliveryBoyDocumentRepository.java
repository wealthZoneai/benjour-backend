package com.wzgai.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wzgai.Entity.DeliveryBoyDocument;
import com.wzgai.Entity.DocumentStatus;
import com.wzgai.Entity.DocumentType;

public interface DeliveryBoyDocumentRepository extends JpaRepository<DeliveryBoyDocument, Long> {

	List<DeliveryBoyDocument> findByDeliveryBoyId(Long deliveryBoyId);
	
	
	DeliveryBoyDocument findByDeliveryBoyIdAndDocumentType(Long deliveryBoyId, DocumentType documentType);

	
	// NEW: Get all VERIFIED documents for a delivery boy
    @Query("SELECT d FROM DeliveryBoyDocument d WHERE d.deliveryBoyId = :deliveryBoyId AND d.status = 'VERIFIED'")
    List<DeliveryBoyDocument> findVerifiedDocumentsByDeliveryBoyId(@Param("deliveryBoyId") Long deliveryBoyId);
    
 // Add these methods
    List<DeliveryBoyDocument> findByStatus(DocumentStatus status);
    List<DeliveryBoyDocument> findByStatusNot(DocumentStatus status);
}
