package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ecommerce.model.entity.Order;
import com.ecommerce.model.entity.Payment;
import com.ecommerce.model.entity.Refund;
import com.ecommerce.repository.OrderMapper;
import com.ecommerce.repository.PaymentMapper;
import com.ecommerce.repository.RefundMapper;
import com.ecommerce.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentMapper paymentMapper;
    private final RefundMapper refundMapper;
    private final OrderMapper orderMapper;
    private final OrderServiceImpl orderService;

    private static final int PAYMENT_STATUS_PENDING = 0;
    private static final int PAYMENT_STATUS_PAID = 1;
    private static final int PAYMENT_STATUS_FAILED = 2;

    private static final int REFUND_STATUS_PENDING = 0;
    private static final int REFUND_STATUS_APPROVED = 1;
    private static final int REFUND_STATUS_COMPLETED = 2;
    private static final int REFUND_STATUS_REJECTED = 3;
    private static final int REFUND_STATUS_FAILED = 4;

    @Override
    @Transactional
    public Map<String, Object> createAlipay(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        Payment payment = new Payment();
        payment.setPaymentNo("ALI" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8));
        payment.setOrderId(orderId);
        payment.setUserId(order.getUserId());
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod("ALIPAY");
        payment.setStatus(PAYMENT_STATUS_PENDING);
        payment.setCreateTime(LocalDateTime.now());
        payment.setUpdateTime(LocalDateTime.now());
        paymentMapper.insert(payment);

        Map<String, Object> result = new HashMap<>();
        result.put("paymentId", payment.getId());
        result.put("paymentNo", payment.getPaymentNo());
        result.put("payUrl", "https://api.alipay.com/mock/pay?orderNo=" + payment.getPaymentNo());
        return result;
    }

    @Override
    @Transactional
    public Map<String, Object> createWechatPay(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        Payment payment = new Payment();
        payment.setPaymentNo("WX" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8));
        payment.setOrderId(orderId);
        payment.setUserId(order.getUserId());
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod("WECHAT");
        payment.setStatus(PAYMENT_STATUS_PENDING);
        payment.setCreateTime(LocalDateTime.now());
        payment.setUpdateTime(LocalDateTime.now());
        paymentMapper.insert(payment);

        Map<String, Object> result = new HashMap<>();
        result.put("paymentId", payment.getId());
        result.put("paymentNo", payment.getPaymentNo());
        result.put("qrCode", "weixin://wxpay/bizpayurl?pr=" + payment.getPaymentNo());
        return result;
    }

    @Override
    @Transactional
    public void handleAlipayCallback(Map<String, String> params) {
        String paymentNo = params.get("out_trade_no");
        String tradeNo = params.get("trade_no");
        String tradeStatus = params.get("trade_status");

        LambdaQueryWrapper<Payment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Payment::getPaymentNo, paymentNo);
        Payment payment = paymentMapper.selectOne(wrapper);

        if (payment == null) {
            return;
        }

        payment.setCallbackData(params.toString());
        payment.setCallbackTime(LocalDateTime.now());

        if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
            payment.setStatus(PAYMENT_STATUS_PAID);
            payment.setTradeNo(tradeNo);
            payment.setPayTime(LocalDateTime.now());
            paymentMapper.updateById(payment);

            orderService.updateOrderStatus(payment.getOrderId(), 1);
        } else {
            payment.setStatus(PAYMENT_STATUS_FAILED);
            paymentMapper.updateById(payment);
        }
    }

    @Override
    @Transactional
    public void handleWechatCallback(Map<String, String> params) {
        String paymentNo = params.get("out_trade_no");
        String transactionId = params.get("transaction_id");
        String resultCode = params.get("result_code");

        LambdaQueryWrapper<Payment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Payment::getPaymentNo, paymentNo);
        Payment payment = paymentMapper.selectOne(wrapper);

        if (payment == null) {
            return;
        }

        payment.setCallbackData(params.toString());
        payment.setCallbackTime(LocalDateTime.now());

        if ("SUCCESS".equals(resultCode)) {
            payment.setStatus(PAYMENT_STATUS_PAID);
            payment.setTradeNo(transactionId);
            payment.setPayTime(LocalDateTime.now());
            paymentMapper.updateById(payment);

            orderService.updateOrderStatus(payment.getOrderId(), 1);
        } else {
            payment.setStatus(PAYMENT_STATUS_FAILED);
            paymentMapper.updateById(payment);
        }
    }

    @Override
    public Payment getPaymentByOrderId(Long orderId) {
        LambdaQueryWrapper<Payment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Payment::getOrderId, orderId);
        return paymentMapper.selectOne(wrapper);
    }

    @Override
    public Payment getPaymentById(Long paymentId) {
        return paymentMapper.selectById(paymentId);
    }

    @Override
    @Transactional
    public Refund applyRefund(Long orderId, String reason) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        Payment payment = getPaymentByOrderId(orderId);
        if (payment == null || payment.getStatus() != PAYMENT_STATUS_PAID) {
            throw new RuntimeException("订单未支付，无法退款");
        }

        Refund refund = new Refund();
        refund.setRefundNo("REF" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8));
        refund.setPaymentId(payment.getId());
        refund.setOrderId(orderId);
        refund.setUserId(order.getUserId());
        refund.setAmount(payment.getAmount());
        refund.setStatus(REFUND_STATUS_PENDING);
        refund.setReason(reason);
        refund.setApplyTime(LocalDateTime.now());
        refund.setCreateTime(LocalDateTime.now());
        refund.setUpdateTime(LocalDateTime.now());
        refundMapper.insert(refund);

        return refund;
    }

    @Override
    public Refund getRefundByOrderId(Long orderId) {
        LambdaQueryWrapper<Refund> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Refund::getOrderId, orderId);
        return refundMapper.selectOne(wrapper);
    }

    @Override
    @Transactional
    public void approveRefund(Long refundId) {
        Refund refund = refundMapper.selectById(refundId);
        if (refund == null) {
            throw new RuntimeException("退款记录不存在");
        }

        refund.setStatus(REFUND_STATUS_APPROVED);
        refund.setHandleTime(LocalDateTime.now());
        refund.setUpdateTime(LocalDateTime.now());
        refundMapper.updateById(refund);

        boolean success = processRefund(refund);
        if (success) {
            refund.setStatus(REFUND_STATUS_COMPLETED);
            refund.setCompleteTime(LocalDateTime.now());
            refundMapper.updateById(refund);

            orderService.updateOrderStatus(refund.getOrderId(), 5);
        } else {
            refund.setStatus(REFUND_STATUS_FAILED);
            refund.setUpdateTime(LocalDateTime.now());
            refundMapper.updateById(refund);
        }
    }

    @Override
    public void rejectRefund(Long refundId, String reason) {
        Refund refund = refundMapper.selectById(refundId);
        if (refund == null) {
            throw new RuntimeException("退款记录不存在");
        }

        refund.setStatus(REFUND_STATUS_REJECTED);
        refund.setRefuseReason(reason);
        refund.setHandleTime(LocalDateTime.now());
        refund.setUpdateTime(LocalDateTime.now());
        refundMapper.updateById(refund);
    }

    private boolean processRefund(Refund refund) {
        return true;
    }
}
