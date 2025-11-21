package com.wzgai.Controller;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wzgai.DTO.EarningsResponse;
import com.wzgai.Entity.Order;
import com.wzgai.Service.OrderService;
import com.wzgai.records.MerchantOrdersResponseWithCounts;
import com.wzgai.records.OrderStatusCountResponse;
import com.wzgai.records.SalesAnalyticsResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/merchant/{merchantId}")
    public ResponseEntity<MerchantOrdersResponseWithCounts> getOrdersByMerchantId(@PathVariable Long merchantId) {
        return ResponseEntity.ok(orderService.getOrdersByMerchantId(merchantId));
    }

    @GetMapping("/GetByOrderStatus")
    public ResponseEntity<MerchantOrdersResponseWithCounts> getOrdersByStatus(
            @RequestParam Long merchantId,
            @RequestParam String orderStatus) {
        return ResponseEntity.ok(orderService.getOrdersByStatus(merchantId, orderStatus));
    }

    @GetMapping("/searchbar")
    public ResponseEntity<MerchantOrdersResponseWithCounts> searchOrders(
            @RequestParam Long merchantId,
            @RequestParam String searchText) {
        return ResponseEntity.ok(orderService.searchOrders(merchantId, searchText));
    }

    @GetMapping("/filterOrdersWithDate")
    public ResponseEntity<MerchantOrdersResponseWithCounts> filterOrders(
            @RequestParam Long merchantId,
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        LocalDateTime single = (date != null) ? LocalDateTime.parse(date + "T00:00:00") : null;
        LocalDateTime start  = (startDate != null) ? LocalDateTime.parse(startDate + "T00:00:00") : null;
        LocalDateTime end    = (endDate != null) ? LocalDateTime.parse(endDate + "T23:59:59") : null;

        return ResponseEntity.ok(orderService.getOrdersByDate(merchantId, single, start, end));
    }

    @GetMapping("/getAllStatusCounts")
    public ResponseEntity<OrderStatusCountResponse> getAllStatusCounts(@RequestParam Long merchantId) {
        return ResponseEntity.ok(orderService.getAllOrderStatusCounts(merchantId));
    }

    @PutMapping("/update-status")
    public ResponseEntity<?> updateOrderStatus(@RequestParam Long orderId,
                                               @RequestParam Order.OrderStatus status,
                                               @RequestParam(required = false) Long merchantId,
                                               @RequestParam(required = false) Long deliveryBoyId,
                                               @RequestParam(required = false) Long customerId) {
        try {
            Order updatedOrder = orderService.updateOrderStatus(orderId, status, merchantId, deliveryBoyId, customerId);
 
            // ✅ Build lightweight response manually to avoid recursion
            Map<String, Object> response = new LinkedHashMap<>();
            response.put("orderId", updatedOrder.getOrderId());
            response.put("orderNumber", updatedOrder.getOrderNumber());
            response.put("status", updatedOrder.getOrderStatus());
            response.put("updatedAt", updatedOrder.getUpdatedAt());
            response.put("orderType", updatedOrder.getOrderType());
            response.put("finalAmount", updatedOrder.getFinalAmount());
 
            // ✅ Safely include related names only (avoid recursion)
            if (updatedOrder.getMerchant() != null)
                response.put("merchantName", updatedOrder.getMerchant().getUsername());
 
            if (updatedOrder.getCustomer() != null)
                response.put("customerName", updatedOrder.getCustomer().getUsername());
 
            if (updatedOrder.getDeliveryBoy() != null)
                response.put("deliveryBoyName", updatedOrder.getDeliveryBoy().getUsername());
 
            return ResponseEntity.ok(response);
 
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
 
 
 
    
    
    
 


    
    
    
    //=================Dashboard API's================================
    
    @GetMapping("/DashBoard/orders/count")
    public ResponseEntity<OrderCountResponse> getOrderCount(
            @RequestParam Long merchantId) {

        long count = orderService.getOrderCountByMerchantId(merchantId);

        OrderCountResponse response = new OrderCountResponse(merchantId, count);
        return ResponseEntity.ok(response);
    }
    
    record OrderCountResponse(Long merchantId, long orderCount) {}
    
    
    
    
    @GetMapping("/DashBoard/GetAllAprovedOrders")
    public ResponseEntity<DeliveredOrderCountResponse> getDeliveredOrderCount(
            @RequestParam Long merchantId) {

        long count = orderService.getDeliveredOrderCount(merchantId);
        return ResponseEntity.ok(new DeliveredOrderCountResponse(merchantId, count));
	    }
    
    record DeliveredOrderCountResponse(Long merchantId, long orderCount) {}
    
    @GetMapping("/DashBoard/sales/analytics")
    public ResponseEntity<SalesAnalyticsResponse> getSalesAnalytics(@RequestParam Long merchantId) {
        return ResponseEntity.ok(orderService.getSalesAnalytics(merchantId));
    }
    
    
    @GetMapping("/DashBoard/earnings")
    public ResponseEntity<EarningsResponse> getEarnings(@RequestParam Long merchantId) {
        return ResponseEntity.ok(orderService.getEarningsByMerchantId(merchantId));
    }
    
}
	
	


 