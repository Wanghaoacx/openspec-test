package com.ecommerce.service.impl;

import com.ecommerce.model.entity.Order;
import com.ecommerce.repository.OrderMapper;
import com.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;

    private static final int ORDER_STATUS_PAID = 1;
    private static final int ORDER_STATUS_SHIPPED = 2;
    private static final int ORDER_STATUS_DELIVERED = 3;
    private static final int ORDER_STATUS_COMPLETED = 4;

    @Override
    public void updateOrderStatus(Long orderId, Integer status) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            return;
        }

        order.setStatus(status);
        order.setUpdateTime(LocalDateTime.now());

        if (status == ORDER_STATUS_PAID) {
            order.setPayTime(LocalDateTime.now());
        } else if (status == ORDER_STATUS_SHIPPED) {
            order.setShipTime(LocalDateTime.now());
        } else if (status == ORDER_STATUS_DELIVERED) {
            order.setDeliveryTime(LocalDateTime.now());
        } else if (status == ORDER_STATUS_COMPLETED) {
            order.setCompleteTime(LocalDateTime.now());
        }

        orderMapper.updateById(order);
    }

    @Override
    public void shipOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null || order.getStatus() != ORDER_STATUS_PAID) {
            throw new RuntimeException("订单状态不正确");
        }

        order.setStatus(ORDER_STATUS_SHIPPED);
        order.setShipTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }

    @Override
    public void confirmReceipt(Long userId, Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null || !order.getUserId().equals(userId)) {
            throw new RuntimeException("订单不存在");
        }

        if (order.getStatus() != ORDER_STATUS_DELIVERED) {
            throw new RuntimeException("订单状态不正确");
        }

        order.setStatus(ORDER_STATUS_COMPLETED);
        order.setCompleteTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }
}
