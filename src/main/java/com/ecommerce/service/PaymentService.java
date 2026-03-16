package com.ecommerce.service;

import com.ecommerce.model.entity.Payment;
import com.ecommerce.model.entity.Refund;

import java.util.Map;

public interface PaymentService {

    Map<String, Object> createAlipay(Long orderId);

    Map<String, Object> createWechatPay(Long orderId);

    void handleAlipayCallback(Map<String, String> params);

    void handleWechatCallback(Map<String, String> params);

    Payment getPaymentByOrderId(Long orderId);

    Payment getPaymentById(Long paymentId);

    Refund applyRefund(Long orderId, String reason);

    Refund getRefundByOrderId(Long orderId);

    void approveRefund(Long refundId);

    void rejectRefund(Long refundId, String reason);
}
