package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.model.entity.Payment;
import com.ecommerce.model.entity.Refund;
import com.ecommerce.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/alipay/{orderId}")
    public Result<Map<String, Object>> createAlipay(@PathVariable Long orderId) {
        Map<String, Object> result = paymentService.createAlipay(orderId);
        return Result.success(result);
    }

    @PostMapping("/wechat/{orderId}")
    public Result<Map<String, Object>> createWechatPay(@PathVariable Long orderId) {
        Map<String, Object> result = paymentService.createWechatPay(orderId);
        return Result.success(result);
    }

    @PostMapping("/callback/alipay")
    public String handleAlipayCallback(@RequestParam Map<String, String> params) {
        paymentService.handleAlipayCallback(params);
        return "success";
    }

    @PostMapping("/callback/wechat")
    public String handleWechatCallback(@RequestParam Map<String, String> params) {
        paymentService.handleWechatCallback(params);
        return "success";
    }

    @GetMapping("/order/{orderId}")
    public Result<Payment> getPaymentByOrderId(@PathVariable Long orderId) {
        Payment payment = paymentService.getPaymentByOrderId(orderId);
        return Result.success(payment);
    }

    @GetMapping("/{paymentId}")
    public Result<Payment> getPaymentById(@PathVariable Long paymentId) {
        Payment payment = paymentService.getPaymentById(paymentId);
        return Result.success(payment);
    }

    @PostMapping("/refund/{orderId}")
    public Result<Refund> applyRefund(@PathVariable Long orderId,
                                       @RequestBody Map<String, String> request) {
        String reason = request.get("reason");
        Refund refund = paymentService.applyRefund(orderId, reason);
        return Result.success(refund);
    }

    @GetMapping("/refund/order/{orderId}")
    public Result<Refund> getRefundByOrderId(@PathVariable Long orderId) {
        Refund refund = paymentService.getRefundByOrderId(orderId);
        return Result.success(refund);
    }

    @PostMapping("/refund/{refundId}/approve")
    public Result<Void> approveRefund(@PathVariable Long refundId) {
        paymentService.approveRefund(refundId);
        return Result.success();
    }

    @PostMapping("/refund/{refundId}/reject")
    public Result<Void> rejectRefund(@PathVariable Long refundId,
                                      @RequestBody Map<String, String> request) {
        String reason = request.get("reason");
        paymentService.rejectRefund(refundId, reason);
        return Result.success();
    }
}
