package com.ecommerce.provider.order;

import com.ecommerce.api.order.OrderApi;
import com.ecommerce.model.entity.Order;
import com.ecommerce.repository.OrderMapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

import java.time.LocalDateTime;
import java.util.UUID;

@DubboService
@RequiredArgsConstructor
public class OrderApiProvider implements OrderApi {

    private final OrderMapper orderMapper;

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {
        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(request.getUserId());
        order.setAddressId(request.getAddressId());
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus(0); // CREATED
        order.setCreateTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.insert(order);

        return toOrderResponse(order);
    }

    @Override
    public OrderResponse getOrderById(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return null;
        }
        return toOrderResponse(order);
    }

    @Override
    public Integer getOrderStatus(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return null;
        }
        return order.getStatus();
    }

    @Override
    public Boolean cancelOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return false;
        }
        order.setStatus(5); // CANCELLED
        order.setCancelTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
        return true;
    }

    @Override
    public Boolean updateOrderStatus(Long orderId, Integer status) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return false;
        }
        order.setStatus(status);
        if (status == 1) { // PAID
            order.setPayTime(LocalDateTime.now());
        } else if (status == 5) { // CANCELLED
            order.setCancelTime(LocalDateTime.now());
        } else if (status == 6) { // EXPIRED
            order.setCancelTime(LocalDateTime.now());
            order.setCancelReason("订单超时未支付");
        }
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
        return true;
    }

    private OrderResponse toOrderResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setOrderNo(order.getOrderNo());
        response.setUserId(order.getUserId());
        response.setAddressId(order.getAddressId());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());
        response.setCreateTime(order.getCreateTime());
        response.setPayTime(order.getPayTime());
        response.setCancelTime(order.getCancelTime());
        return response;
    }

    private String generateOrderNo() {
        return "ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
