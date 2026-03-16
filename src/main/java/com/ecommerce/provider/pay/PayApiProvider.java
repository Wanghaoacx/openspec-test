package com.ecommerce.provider.pay;

import com.ecommerce.api.pay.PayApi;
import com.ecommerce.model.entity.Payment;
import com.ecommerce.repository.PaymentMapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.Map;
import java.util.UUID;

@DubboService
@RequiredArgsConstructor
public class PayApiProvider implements PayApi {

    private final PaymentMapper paymentMapper;

    @Override
    public PayResponse createPayment(CreatePayRequest request) {
        Payment payment = new Payment();
        payment.setPaymentNo(generatePaymentNo());
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPayMethod());
        payment.setStatus(0); // PENDING
        payment.setCreateTime(java.time.LocalDateTime.now());
        paymentMapper.insert(payment);

        PayResponse response = new PayResponse();
        response.setPaymentNo(payment.getPaymentNo());
        response.setStatus(payment.getStatus());

        // Generate pay URL based on payment method
        String payUrl = generatePayUrl(request.getPayMethod(), payment.getPaymentNo());
        response.setPayUrl(payUrl);

        return response;
    }

    @Override
    public Integer getPaymentStatus(String paymentNo) {
        Payment payment = paymentMapper.selectByPaymentNo(paymentNo);
        if (payment == null) {
            return null;
        }
        return payment.getStatus();
    }

    @Override
    public Boolean handlePaymentCallback(Map<String, String> params) {
        String paymentNo = params.get("out_trade_no");
        String tradeStatus = params.get("trade_status");

        Payment payment = paymentMapper.selectByPaymentNo(paymentNo);
        if (payment == null) {
            return false;
        }

        if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
            payment.setStatus(1); // SUCCESS
        } else {
            payment.setStatus(2); // FAILED
        }
        payment.setCallbackTime(java.time.LocalDateTime.now());
        payment.setCallbackData(params.toString());
        paymentMapper.updateById(payment);
        return true;
    }

    private String generatePaymentNo() {
        return "PAY" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generatePayUrl(String payMethod, String paymentNo) {
        if ("ALIPAY".equals(payMethod)) {
            return "https://alipay.com/pay?out_trade_no=" + paymentNo;
        } else if ("WECHAT".equals(payMethod)) {
            return "wechat://pay?out_trade_no=" + paymentNo;
        }
        return paymentNo;
    }
}
