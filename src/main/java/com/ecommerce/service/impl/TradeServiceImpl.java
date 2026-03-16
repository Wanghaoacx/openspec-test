package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ecommerce.model.entity.Order;
import com.ecommerce.model.entity.Product;
import com.ecommerce.model.entity.OrderItem;
import com.ecommerce.model.vo.CartVO;
import com.ecommerce.repository.OrderItemMapper;
import com.ecommerce.repository.OrderMapper;
import com.ecommerce.repository.ProductMapper;
import com.ecommerce.service.CartService;
import com.ecommerce.service.ProductService;
import com.ecommerce.service.TradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TradeServiceImpl implements TradeService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final ProductMapper productMapper;
    private final CartService cartService;
    private final ProductService productService;

    private static final int ORDER_STATUS_PENDING = 0;
    private static final int ORDER_STATUS_PAID = 1;
    private static final int ORDER_STATUS_CANCELLED = 5;

    @Override
    @Transactional
    public Order createOrder(Long userId, Long addressId) {
        List<CartVO> cartItems = cartService.getCartList(userId);
        if (cartItems == null || cartItems.isEmpty()) {
            throw new RuntimeException("购物车为空");
        }

        for (CartVO item : cartItems) {
            if (item.isStockInsufficient()) {
                throw new RuntimeException("商品库存不足: " + item.getProductName());
            }
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartVO item : cartItems) {
            Product product = productMapper.selectById(item.getProductId());

            productService.deductStock(item.getProductId(), item.getQuantity());

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(product.getId());
            orderItem.setProductName(product.getName());
            orderItem.setProductPrice(product.getPrice());
            orderItem.setImageUrl(product.getImageUrl());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            orderItem.setCreateTime(LocalDateTime.now());
            orderItem.setUpdateTime(LocalDateTime.now());
            orderItems.add(orderItem);

            totalAmount = totalAmount.add(orderItem.getTotalPrice());
        }

        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(userId);
        order.setAddressId(addressId);
        order.setTotalAmount(totalAmount);
        order.setStatus(ORDER_STATUS_PENDING);
        order.setCreateTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.insert(order);

        for (OrderItem item : orderItems) {
            item.setOrderId(order.getId());
            orderItemMapper.insert(item);
        }

        cartService.clearCart(userId);

        return order;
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
    @Transactional
    public void payOrder(Long userId, Long orderId) {
        Order order = orderMapper.selectById(orderId);

        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        if (!order.getUserId().equals(userId)) {
            throw new RuntimeException("无权访问该订单");
        }

        if (order.getStatus() == ORDER_STATUS_PAID) {
            throw new RuntimeException("该订单已支付");
        }

        if (order.getStatus() != ORDER_STATUS_PENDING) {
            throw new RuntimeException("订单状态不正确");
        }

        order.setStatus(ORDER_STATUS_PAID);
        order.setPayTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }

    @Override
    @Transactional
    public void cancelOrder(Long userId, Long orderId) {
        Order order = orderMapper.selectById(orderId);

        if (order == null || !order.getUserId().equals(userId)) {
            throw new RuntimeException("订单不存在");
        }

        if (order.getStatus() != ORDER_STATUS_PENDING) {
            throw new RuntimeException("已支付订单不可取消");
        }

        LambdaQueryWrapper<OrderItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OrderItem::getOrderId, orderId);
        List<OrderItem> items = orderItemMapper.selectList(wrapper);

        for (OrderItem item : items) {
            productService.rollbackStock(item.getProductId(), item.getQuantity());
        }

        order.setStatus(ORDER_STATUS_CANCELLED);
        order.setCancelTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }

    @Override
    @Transactional
    public void cancelExpiredOrders() {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getStatus, ORDER_STATUS_PENDING);
        wrapper.le(Order::getCreateTime, LocalDateTime.now().minusMinutes(30));

        List<Order> expiredOrders = orderMapper.selectList(wrapper);

        for (Order order : expiredOrders) {
            LambdaQueryWrapper<OrderItem> itemWrapper = new LambdaQueryWrapper<>();
            itemWrapper.eq(OrderItem::getOrderId, order.getId());
            List<OrderItem> items = orderItemMapper.selectList(itemWrapper);

            for (OrderItem item : items) {
                productService.rollbackStock(item.getProductId(), item.getQuantity());
            }

            order.setStatus(ORDER_STATUS_CANCELLED);
            order.setCancelTime(LocalDateTime.now());
            order.setCancelReason("订单超时未支付");
            order.setUpdateTime(LocalDateTime.now());
            orderMapper.updateById(order);
        }
    }

    private String generateOrderNo() {
        return "ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
