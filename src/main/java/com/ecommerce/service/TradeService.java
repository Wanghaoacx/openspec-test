package com.ecommerce.service;

import com.ecommerce.model.entity.Order;

public interface TradeService {

    Order createOrder(Long userId, Long addressId);

    void payOrder(Long userId, Long orderId);

    void cancelOrder(Long userId, Long orderId);

    void cancelExpiredOrders();
}
