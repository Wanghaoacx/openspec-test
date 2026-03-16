package com.ecommerce.api.order;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Order Dubbo API
 */
public interface OrderApi {

    /**
     * Create order request
     */
    class CreateOrderRequest implements Serializable {
        private Long userId;
        private Long addressId;
        private Long productId;
        private Integer quantity;
        private BigDecimal totalAmount;

        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Long getAddressId() { return addressId; }
        public void setAddressId(Long addressId) { this.addressId = addressId; }
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
        public BigDecimal getTotalAmount() { return totalAmount; }
        public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    }

    /**
     * Order response
     */
    class OrderResponse implements Serializable {
        private Long id;
        private String orderNo;
        private Long userId;
        private Long addressId;
        private BigDecimal totalAmount;
        private Integer status;
        private LocalDateTime createTime;
        private LocalDateTime payTime;
        private LocalDateTime cancelTime;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getOrderNo() { return orderNo; }
        public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Long getAddressId() { return addressId; }
        public void setAddressId(Long addressId) { this.addressId = addressId; }
        public BigDecimal getTotalAmount() { return totalAmount; }
        public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
        public Integer getStatus() { return status; }
        public void setStatus(Integer status) { this.status = status; }
        public LocalDateTime getCreateTime() { return createTime; }
        public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
        public LocalDateTime getPayTime() { return payTime; }
        public void setPayTime(LocalDateTime payTime) { this.payTime = payTime; }
        public LocalDateTime getCancelTime() { return cancelTime; }
        public void setCancelTime(LocalDateTime cancelTime) { this.cancelTime = cancelTime; }
    }

    /**
     * Create order
     * @param request order creation request
     * @return order response
     */
    OrderResponse createOrder(CreateOrderRequest request);

    /**
     * Get order by ID
     * @param orderId order ID
     * @return order response
     */
    OrderResponse getOrderById(Long orderId);

    /**
     * Get order status
     * @param orderId order ID
     * @return order status (0: CREATED, 1: PAID, 5: CANCELLED, 6: EXPIRED)
     */
    Integer getOrderStatus(Long orderId);

    /**
     * Cancel order
     * @param orderId order ID
     * @return true if cancelled successfully
     */
    Boolean cancelOrder(Long orderId);

    /**
     * Update order status
     * @param orderId order ID
     * @param status new status
     * @return true if updated successfully
     */
    Boolean updateOrderStatus(Long orderId, Integer status);
}
