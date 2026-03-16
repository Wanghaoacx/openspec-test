package com.ecommerce.service;

public interface OrderService {

    void updateOrderStatus(Long orderId, Integer status);

    void shipOrder(Long orderId);

    void confirmReceipt(Long userId, Long orderId);
}
