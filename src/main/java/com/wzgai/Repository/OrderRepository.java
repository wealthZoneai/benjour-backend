package com.wzgai.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wzgai.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

	  @Query("SELECT o FROM Order o WHERE o.merchant.id = :merchantId")
	  List<Order> findOrdersByMerchantId(@Param("merchantId") Long merchantId);
	  
	  @Query("SELECT o FROM Order o WHERE o.merchant.id = :merchantId AND o.orderStatus = :status")
	    List<Order> findOrdersByMerchantAndStatus(Long merchantId, Order.OrderStatus status);
 
	  
	    // Search: orderId OR customer name (with items)
	  @Query("SELECT o FROM Order o LEFT JOIN FETCH o.orderItems "
		        + "WHERE o.merchant.id = :merchantId AND ("
		        + "LOWER(o.orderNumber) LIKE LOWER(CONCAT('%', :searchText, '%')) OR "
		        + "LOWER(o.customer.username) LIKE LOWER(CONCAT('%', :searchText, '%')))"
		)
		List<Order> searchOrders(Long merchantId, String searchText);

	    Optional<Order> findByOrderNumberAndMerchant_Id(String orderNumber, Long merchantId);

	    
	    @Query("""
	    	       SELECT o FROM Order o
	    	       WHERE o.merchant.id = :merchantId
	    	       AND (
	    	               (:singleDate IS NOT NULL AND DATE(o.createdAt) = DATE(:singleDate))
	    	               OR (:startDate IS NOT NULL AND :endDate IS NOT NULL AND o.createdAt BETWEEN :startDate AND :endDate)
	    	           )
	    	       ORDER BY o.createdAt DESC
	    	       """)
	    	List<Order> findOrdersByDateRange(Long merchantId,
	    	                                  LocalDateTime singleDate,
	    	                                  LocalDateTime startDate,
	    	                                  LocalDateTime endDate);
	    
	    
	    Optional<Order> findByOrderNumber(String orderNumber);

	    @Query("SELECT COUNT(o) FROM Order o WHERE o.merchant.id = :merchantId")
	    long countByMerchantId(@Param("merchantId") Long merchantId);
	    
	    @Query("SELECT COUNT(o) FROM Order o WHERE o.merchant.id = :merchantId AND o.orderStatus = com.wzgai.Entity.Order$OrderStatus.DELIVERED")
	    long countDeliveredOrdersByMerchantId(@Param("merchantId") Long merchantId);

	    @Query("""
	           SELECT o.orderStatus, COUNT(o)
	           FROM Order o
	           WHERE o.merchant.id = :merchantId
	           GROUP BY o.orderStatus
	           """)
	    List<Object[]> countOrderStatusByMerchantId(@Param("merchantId") Long merchantId);
	    
		    
	    
	    @Query("""
	           SELECT o.orderStatus, COUNT(o)
	           FROM Order o
	           WHERE o.merchant.id = :merchantId
	           GROUP BY o.orderStatus
	           """)
	    List<Object[]> countAllStatusByMerchantId(@Param("merchantId") Long merchantId);

	    @Query("""
	           SELECT o.orderStatus, COUNT(o)
	           FROM Order o
	           WHERE o IN :orders
	           GROUP BY o.orderStatus
	           """)
	    List<Object[]> countStatusForOrders(@Param("orders") List<Order> orders);
	    
	    
	    @Query(value = """
	    	    SELECT 
	    	        dow_label AS day_of_week,
	    	        COUNT(o.order_id) AS order_count,
	    	        COALESCE(SUM(o.final_amount), 0) AS total_sales
	    	    FROM (
	    	        SELECT 
	    	            o.*,
	    	            CASE DAYOFWEEK(o.created_at)
	    	                WHEN 1 THEN 'SUN'
	    	                WHEN 2 THEN 'MON'
	    	                WHEN 3 THEN 'TUE'
	    	                WHEN 4 THEN 'WED'
	    	                WHEN 5 THEN 'THU'
	    	                WHEN 6 THEN 'FRI'
	    	                WHEN 7 THEN 'SAT'
	    	            END AS dow_label
	    	        FROM orders o
	    	        WHERE o.merchant_id = :merchantId 
	    	          AND o.order_status = 'DELIVERED'
	    	    ) o
	    	    GROUP BY dow_label
	    	    ORDER BY FIELD(dow_label, 'SUN', 'MON', 'TUE', 'WED', 'THU', 'FRI', 'SAT')
	    	    """, nativeQuery = true)
	    	List<Object[]> getWeeklySalesByMerchantId(@Param("merchantId") Long merchantId);


//	    	@Query(value = """
//	    		    SELECT 
//	    		        YEAR(o.created_at) AS year,
//	    		        COUNT(o.order_id) AS order_count,
//	    		        COALESCE(SUM(o.final_amount), 0) AS total_sales
//	    		    FROM orders o
//	    		    WHERE o.merchant_id = :merchantId 
//	    		      AND o.order_status = 'DELIVERED'
//	    		      AND YEAR(o.created_at) BETWEEN :startYear AND :endYear
//	    		    GROUP BY YEAR(o.created_at)
//	    		    ORDER BY YEAR(o.created_at)
//	    		    """, nativeQuery = true)
//	    		List<Object[]> getYearlySalesByMerchantId(
//	    		        @Param("merchantId") Long merchantId,
//	    		        @Param("startYear") int startYear,
//	    		        @Param("endYear") int endYear);
	    		
	    		
	    		// In OrderRepository.java

	    		@Query(value = """
	    		    SELECT COALESCE(SUM(o.final_amount), 0)
	    		    FROM orders o
	    		    WHERE o.merchant_id = :merchantId
	    		      AND o.order_status = 'DELIVERED'
	    		      AND DATE(o.created_at) = CURDATE()
	    		    """, nativeQuery = true)
	    		BigDecimal getTodayEarnings(@Param("merchantId") Long merchantId);

	    		@Query(value = """
	    		    SELECT COALESCE(SUM(o.final_amount), 0)
	    		    FROM orders o
	    		    WHERE o.merchant_id = :merchantId
	    		      AND o.order_status = 'DELIVERED'
	    		      AND YEARWEEK(o.created_at, 1) = YEARWEEK(CURDATE(), 1)
	    		    """, nativeQuery = true)
	    		BigDecimal getThisWeekEarnings(@Param("merchantId") Long merchantId);

	    		@Query(value = """
	    		    SELECT COALESCE(SUM(o.final_amount), 0)
	    		    FROM orders o
	    		    WHERE o.merchant_id = :merchantId
	    		      AND o.order_status = 'DELIVERED'
	    		      AND YEAR(o.created_at) = YEAR(CURDATE())
	    		      AND MONTH(o.created_at) = MONTH(CURDATE())
	    		    """, nativeQuery = true)
	    		BigDecimal getThisMonthEarnings(@Param("merchantId") Long merchantId);

	    		@Query(value = """
	    		    SELECT COALESCE(SUM(o.final_amount), 0)
	    		    FROM orders o
	    		    WHERE o.merchant_id = :merchantId
	    		      AND o.order_status = 'DELIVERED'
	    		    """, nativeQuery = true)
	    		BigDecimal getTotalEarnings(@Param("merchantId") Long merchantId);
	    		
	    		@Query(value = """
	    			    SELECT 
	    			        YEAR(o.created_at) AS year,
	    			        COUNT(o.order_id) AS order_count,
	    			        COALESCE(SUM(o.final_amount), 0) AS total_sales
	    			    FROM orders o
	    			    WHERE o.merchant_id = :merchantId 
	    			      AND o.order_status = 'DELIVERED'
	    			    GROUP BY YEAR(o.created_at)
	    			    ORDER BY YEAR(o.created_at)
	    			    """, nativeQuery = true)
	    			List<Object[]> getAllYearsSalesByMerchantId(@Param("merchantId") Long merchantId);
	    
}