package com.ecommerce.provider.trade;

import com.ecommerce.api.order.OrderApi;
import com.ecommerce.api.pay.PayApi;
import com.ecommerce.api.trade.TradeApi;
import com.ecommerce.model.entity.Product;
import com.ecommerce.repository.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@DubboService
@RequiredArgsConstructor
public class TradeApiProvider implements TradeApi {

    @DubboReference
    private OrderApi orderApi;

    @DubboReference
    private PayApi payApi;

    private final ProductMapper productMapper;

    @Override
    public TradeResponse createTrade(CreateTradeRequest request) {
        TradeResponse response = new TradeResponse();

        try {
            // 1. Get product info
            Product product = productMapper.selectById(request.getProductId());
            if (product == null) {
                response.setStatus(-1);
                response.setMessage("商品不存在");
                return response;
            }

            // 2. Calculate total amount
            BigDecimal totalAmount = product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()));

            // 3. Create order via OrderApi
            OrderApi.CreateOrderRequest orderRequest = new OrderApi.CreateOrderRequest();
            orderRequest.setUserId(request.getUserId());
            orderRequest.setAddressId(request.getAddressId());
            orderRequest.setProductId(request.getProductId());
            orderRequest.setQuantity(request.getQuantity());
            orderRequest.setTotalAmount(totalAmount);

            OrderApi.OrderResponse orderResponse = orderApi.createOrder(orderRequest);

            response.setTradeNo(orderResponse.getOrderNo());
            response.setOrderId(orderResponse.getId());
            response.setStatus(orderResponse.getStatus());
            response.setMessage("交易创建成功");
            response.setStatus(0); // CREATED

        } catch (Exception e) {
            response.setStatus(-1);
            response.setMessage("交易创建失败: " + e.getMessage());
        }

        return response;
    }

    @Override
    public Integer getTradeStatus(String tradeNo) {
        // Query order by order number
        OrderApi.OrderResponse order = orderApi.getOrderById(getOrderIdByTradeNo(tradeNo));
        if (order == null) {
            return null;
        }
        return order.getStatus();
    }

    @Override
    public Boolean cancelTrade(String tradeNo) {
        Long orderId = getOrderIdByTradeNo(tradeNo);
        return orderApi.cancelOrder(orderId);
    }

    private Long getOrderIdByTradeNo(String tradeNo) {
        // In practice, this should query by order number
        // For now, assume tradeNo is the order ID
        try {
            return Long.parseLong(tradeNo.replace("ORD", ""));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
