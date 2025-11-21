package com.wzgai.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wzgai.DTO.EarningsResponse;
import com.wzgai.Entity.CustomerAddress;
import com.wzgai.Entity.Order;
import com.wzgai.Exception.OrderNotFoundException;
import com.wzgai.Repository.OrderRepository;
import com.wzgai.records.MerchantOrdersResponseWithCounts;
import com.wzgai.records.OrderResponse;
import com.wzgai.records.OrderStatusCountResponse;
import com.wzgai.records.SalesAnalyticsResponse;
import com.wzgai.records.StatusCountItem;
import com.wzgai.records.WeeklySalesResponse;
import com.wzgai.records.YearlySalesResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;


    private OrderResponse mapToOrderResponse(Order order) {
        CustomerAddress address = order.getCustomerAddress();

        String deliveryAddress = (address != null)
            ? String.format("%s, %s, %s, %s%s",
                address.getDoorNo() != null ? address.getDoorNo() : "",
                address.getStreetName() != null ? address.getStreetName() : "",
                address.getAddress() != null ? address.getAddress() : "",
                address.getLandmark() != null ? address.getLandmark() + ", " : "",
                address.getSaveAs() != null ? " (" + address.getSaveAs() + ")" : ""
            ).replaceAll(",\\s*,", ",").replaceAll("^,\\s*|\\s*,$", "").trim()
            : "Pickup";

        String receiverPhone = (address != null && address.getReceiverPhNO() != null)
            ? String.valueOf(address.getReceiverPhNO())
            : null;

        List<OrderResponse.ItemDetail> items = order.getOrderItems().stream()
            .map(item -> new OrderResponse.ItemDetail(
                item.getProductName(),
                item.getQuantity(),
                item.getTotalPrice()
            ))
            .toList();

        return new OrderResponse(
            order.getOrderId(),
            order.getOrderTime(),
            order.getCustomer().getUsername(),
            order.getCustomer().getEmail(),
            order.getContactNumber(),
            receiverPhone,
            items,
            order.getFinalAmount(),
            order.getOrderStatus().name(),
            order.getOrderNumber(),
            deliveryAddress
        );
    }

    private List<StatusCountItem> toStatusCountList(List<Object[]> result) {
        return result.stream()
                .map(arr -> new StatusCountItem(
                        ((Order.OrderStatus) arr[0]).name(),
                        (Long) arr[1]
                ))
                .toList();
    }


    private MerchantOrdersResponseWithCounts buildResponse(Long merchantId, List<Order> orders) {
        List<OrderResponse> dtos = orders.stream()
                                         .map(this::mapToOrderResponse)
                                         .toList();

        List<Object[]> countData = orderRepository.countStatusForOrders(orders);
        List<StatusCountItem> statusCounts = toStatusCountList(countData);

        return new MerchantOrdersResponseWithCounts(merchantId, dtos, statusCounts);
    }

 
    @Transactional(readOnly = true)
    public MerchantOrdersResponseWithCounts getOrdersByMerchantId(Long merchantId) {
        List<Order> orders = orderRepository.findOrdersByMerchantId(merchantId);
        if (orders.isEmpty()) {
            throw new OrderNotFoundException("No Orders found for merchant ID: " + merchantId);
        }
        return buildResponse(merchantId, orders);
    }

   
    @Transactional(readOnly = true)
    public MerchantOrdersResponseWithCounts getOrdersByStatus(Long merchantId, String status) {
        Order.OrderStatus orderStatus;
        try {
            orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new OrderNotFoundException("Invalid Order Status: " + status);
        }

        List<Order> orders = orderRepository.findOrdersByMerchantAndStatus(merchantId, orderStatus);
        if (orders.isEmpty()) {
            throw new OrderNotFoundException("No Orders found with status: " + status);
        }
        return buildResponse(merchantId, orders);
    }

    @Transactional(readOnly = true)
    public MerchantOrdersResponseWithCounts searchOrders(Long merchantId, String searchText) {
        Optional<Order> exactMatch = orderRepository.findByOrderNumberAndMerchant_Id(searchText, merchantId);

        List<Order> orders;
        if (exactMatch.isPresent()) {
            orders = List.of(exactMatch.get());
        } else {
            orders = orderRepository.searchOrders(merchantId, searchText);
            if (orders.isEmpty()) {
                throw new OrderNotFoundException("No orders found for: " + searchText);
            }
        }
        return buildResponse(merchantId, orders);
    }

    @Transactional(readOnly = true)
    public MerchantOrdersResponseWithCounts getOrdersByDate(Long merchantId,
                                                           LocalDateTime singleDate,
                                                           LocalDateTime startDate,
                                                           LocalDateTime endDate) {
        List<Order> orders = orderRepository.findOrdersByDateRange(merchantId, singleDate, startDate, endDate);
        if (orders.isEmpty()) {
            throw new OrderNotFoundException("No Orders found for the given date(s)");
        }
        return buildResponse(merchantId, orders);
    }


    @Transactional(readOnly = true)
    public OrderStatusCountResponse getAllOrderStatusCounts(Long merchantId) {
        List<Object[]> result = orderRepository.countAllStatusByMerchantId(merchantId);
        List<StatusCountItem> counts = toStatusCountList(result);
        return new OrderStatusCountResponse(merchantId, counts);
    }
    
    @Transactional
    public Order updateOrderStatus(Long orderId,
                                   Order.OrderStatus newStatus,
                                   Long merchantId,
                                   Long deliveryBoyId,
                                   Long customerId) {
 
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
 
        Order.OrderStatus currentStatus = order.getOrderStatus();
 
        // ✅ Validate allowed transitions
        if (!isValidTransition(currentStatus, newStatus)) {
            throw new IllegalArgumentException(
                    "Invalid status transition: " + currentStatus + " → " + newStatus);
        }
 
        // ✅ Validate merchant for merchant-specific updates
        if (newStatus == Order.OrderStatus.PREPARING ||
            newStatus == Order.OrderStatus.READY ||
            newStatus == Order.OrderStatus.ASSIGNED) {
 
            if (merchantId == null)
                throw new IllegalArgumentException("Merchant ID required for this status update");
 
            if (order.getMerchant() == null || !order.getMerchant().getId().equals(merchantId))
                throw new IllegalArgumentException("Unauthorized merchant access");
        }
 
        // ✅ Validate delivery boy for delivery updates
        if (newStatus == Order.OrderStatus.OUTFORDELIVERY ||
            newStatus == Order.OrderStatus.DELIVERED) {
 
            if (deliveryBoyId == null)
                throw new IllegalArgumentException("Delivery Boy ID required for this status update");
 
            if (order.getDeliveryBoy() == null || !order.getDeliveryBoy().getId().equals(deliveryBoyId))
                throw new IllegalArgumentException("Unauthorized delivery boy access");
        }
 
        // ✅ Cancellation allowed by merchant, customer, or delivery boy
        if (newStatus == Order.OrderStatus.CANCELLED) {
            boolean authorized =
                    (merchantId != null && order.getMerchant() != null && order.getMerchant().getId().equals(merchantId)) ||
                    (deliveryBoyId != null && order.getDeliveryBoy() != null && order.getDeliveryBoy().getId().equals(deliveryBoyId)) ||
                    (customerId != null && order.getCustomer() != null && order.getCustomer().getId().equals(customerId));
 
            if (!authorized)
                throw new IllegalArgumentException("Unauthorized: Only the merchant, delivery boy, or customer can cancel this order");
        }
 
        // ✅ Save updated status
        order.setOrderStatus(newStatus);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }
 
    // ✅ Allowed Transitions (with cancel logic)
    private boolean isValidTransition(Order.OrderStatus current, Order.OrderStatus next) {
        if (next == Order.OrderStatus.CANCELLED)
            return true;
 
        switch (current) {
            case PLACED:
                return next == Order.OrderStatus.PREPARING;
            case PREPARING:
                return next == Order.OrderStatus.READY;
            case READY:
                return next == Order.OrderStatus.ASSIGNED;
            case ASSIGNED:
                return next == Order.OrderStatus.OUTFORDELIVERY;
            case OUTFORDELIVERY:
                return next == Order.OrderStatus.DELIVERED;
            default:
                return false;
        }
    }
	
  


    //=================Dashboard API's================================

    
    public long getOrderCountByMerchantId(Long merchantId) {
        if (merchantId == null) {
            throw new IllegalArgumentException("merchantId must not be null");
        }
        return orderRepository.countByMerchantId(merchantId);
    }
    
    
    public long getDeliveredOrderCount(Long merchantId) {
        if (merchantId == null) {
            throw new IllegalArgumentException("merchantId must not be null");
        }
        return orderRepository.countDeliveredOrdersByMerchantId(merchantId);
    }
    
    

 
    @Transactional(readOnly = true)
    public SalesAnalyticsResponse getSalesAnalytics(Long merchantId) {
        if (merchantId == null) throw new IllegalArgumentException("merchantId must not be null");

        // === WEEKLY (unchanged) ===
        List<Object[]> weeklyRaw = orderRepository.getWeeklySalesByMerchantId(merchantId);
        Map<String, WeeklySalesResponse> weeklyMap = new LinkedHashMap<>();
        for (Object[] row : weeklyRaw) {
            String day = (String) row[0];
            Long count = ((Number) row[1]).longValue();
            BigDecimal sales = row[2] != null ? (BigDecimal) row[2] : BigDecimal.ZERO;
            weeklyMap.put(day, new WeeklySalesResponse(day, count, sales));
        }
        fillMissingWeekly(weeklyMap);

        // === YEARLY: Get ALL years with data (no fixed range) ===
        List<Object[]> yearlyRaw = orderRepository.getAllYearsSalesByMerchantId(merchantId);
        List<YearlySalesResponse> yearlyList = yearlyRaw.stream()
            .map(row -> new YearlySalesResponse(
                String.valueOf(row[0]),
                ((Number) row[1]).longValue(),
                row[2] != null ? (BigDecimal) row[2] : BigDecimal.ZERO
            ))
            .sorted(Comparator.comparing(YearlySalesResponse::year))
            .toList();

        return new SalesAnalyticsResponse(merchantId, weeklyMap, yearlyList);
    }

    private void fillMissingWeekly(Map<String, WeeklySalesResponse> map) {
        String[] days = {"SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"};
        for (String day : days) {
            map.putIfAbsent(day, new WeeklySalesResponse(day, 0L, BigDecimal.ZERO));
        }
    
    }
    


    @Transactional(readOnly = true)
    public EarningsResponse getEarningsByMerchantId(Long merchantId) {
        if (merchantId == null) {
            throw new IllegalArgumentException("merchantId must not be null");
        }

        BigDecimal today = orderRepository.getTodayEarnings(merchantId);
        BigDecimal week = orderRepository.getThisWeekEarnings(merchantId);
        BigDecimal month = orderRepository.getThisMonthEarnings(merchantId);
        BigDecimal total = orderRepository.getTotalEarnings(merchantId);

        return new EarningsResponse(merchantId, today, week, month, total);
    }
}
