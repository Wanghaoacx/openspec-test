package com.ecommerce.api.pay;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Map;

/**
 * Payment Dubbo API
 */
public interface PayApi {

    /**
     * Create payment request
     */
    class CreatePayRequest implements Serializable {
        private Long orderId;
        private BigDecimal amount;
        private String payMethod;

        public Long getOrderId() { return orderId; }
        public void setOrderId(Long orderId) { this.orderId = orderId; }
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
        public String getPayMethod() { return payMethod; }
        public void setPayMethod(String payMethod) { this.payMethod = payMethod; }
    }

    /**
     * Payment response
     */
    class PayResponse implements Serializable {
        private String paymentNo;
        private String payUrl;
        private Integer status;

        public String getPaymentNo() { return paymentNo; }
        public void setPaymentNo(String paymentNo) { this.paymentNo = paymentNo; }
        public String getPayUrl() { return payUrl; }
        public void setPayUrl(String payUrl) { this.payUrl = payUrl; }
        public Integer getStatus() { return status; }
        public void setStatus(Integer status) { this.status = status; }
    }

    /**
     * Create payment
     * @param request payment request
     * @return payment response with pay URL
     */
    PayResponse createPayment(CreatePayRequest request);

    /**
     * Query payment status
     * @param paymentNo payment number
     * @return payment status (0: PENDING, 1: SUCCESS, 2: FAILED)
     */
    Integer getPaymentStatus(String paymentNo);

    /**
     * Handle payment callback
     * @param params callback parameters
     * @return true if handled successfully
     */
    Boolean handlePaymentCallback(Map<String, String> params);
}
