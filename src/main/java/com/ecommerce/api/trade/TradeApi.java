package com.ecommerce.api.trade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Map;

/**
 * Trade Dubbo API
 */
public interface TradeApi {

    /**
     * Create trade request
     */
    class CreateTradeRequest implements Serializable {
        private Long userId;
        private Long addressId;
        private Long productId;
        private Integer quantity;

        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Long getAddressId() { return addressId; }
        public void setAddressId(Long addressId) { this.addressId = addressId; }
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }

    /**
     * Trade response
     */
    class TradeResponse implements Serializable {
        private String tradeNo;
        private Long orderId;
        private Integer status;
        private String message;

        public String getTradeNo() { return tradeNo; }
        public void setTradeNo(String tradeNo) { this.tradeNo = tradeNo; }
        public Long getOrderId() { return orderId; }
        public void setOrderId(Long orderId) { this.orderId = orderId; }
        public Integer getStatus() { return status; }
        public void setStatus(Integer status) { this.status = status; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    /**
     * Create trade (order)
     * @param request trade creation request
     * @return trade response
     */
    TradeResponse createTrade(CreateTradeRequest request);

    /**
     * Get trade status
     * @param tradeNo trade number
     * @return trade status (0: CREATED, 1: PAID, 5: CANCELLED, 6: EXPIRED)
     */
    Integer getTradeStatus(String tradeNo);

    /**
     * Cancel trade
     * @param tradeNo trade number
     * @return true if cancelled successfully
     */
    Boolean cancelTrade(String tradeNo);
}
