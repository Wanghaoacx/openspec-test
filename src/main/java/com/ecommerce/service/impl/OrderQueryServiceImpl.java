package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.model.entity.Order;
import com.ecommerce.model.entity.OrderItem;
import com.ecommerce.model.vo.OrderDetailVO;
import com.ecommerce.model.vo.OrderItemVO;
import com.ecommerce.model.vo.OrderVO;
import com.ecommerce.repository.OrderItemMapper;
import com.ecommerce.repository.OrderMapper;
import com.ecommerce.service.OrderQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderQueryServiceImpl implements OrderQueryService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    @Override
    public Page<OrderVO> getOrderList(Long userId, Integer status, int page, int size) {
        Page<Order> orderPage = new Page<>(page, size);
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId);
        if (status != null) {
            wrapper.eq(Order::getStatus, status);
        }
        wrapper.orderByDesc(Order::getCreateTime);

        Page<Order> result = orderMapper.selectPage(orderPage, wrapper);

        Page<OrderVO> voPage = new Page<>(result.getCurrent(), result.getSize(), result.getTotal());
        List<OrderVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);

        return voPage;
    }

    @Override
    public OrderDetailVO getOrderDetail(Long userId, Long orderId) {
        Order order = orderMapper.selectById(orderId);

        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        if (!order.getUserId().equals(userId)) {
            throw new RuntimeException("无权访问该订单");
        }

        OrderDetailVO detailVO = new OrderDetailVO();
        detailVO.setId(order.getId());
        detailVO.setOrderNo(order.getOrderNo());
        detailVO.setStatus(order.getStatus());
        detailVO.setTotalAmount(order.getTotalAmount());
        detailVO.setCreateTime(order.getCreateTime());
        detailVO.setUpdateTime(order.getUpdateTime());
        detailVO.setAddressId(order.getAddressId());
        detailVO.setPaymentMethod(order.getPaymentMethod());
        detailVO.setPaymentTime(order.getPaymentTime());

        List<OrderItem> orderItems = orderItemMapper.selectList(
                new LambdaQueryWrapper<OrderItem>().eq(OrderItem::getOrderId, orderId)
        );

        List<OrderItemVO> itemVOList = orderItems.stream()
                .map(item -> {
                    OrderItemVO vo = new OrderItemVO();
                    vo.setId(item.getId());
                    vo.setProductId(item.getProductId());
                    vo.setProductName(item.getProductName());
                    vo.setProductImage(item.getImageUrl());
                    vo.setPrice(item.getProductPrice());
                    vo.setQuantity(item.getQuantity());
                    vo.setTotalPrice(item.getTotalPrice());
                    return vo;
                })
                .collect(Collectors.toList());

        detailVO.setItems(itemVOList);

        return detailVO;
    }

    private OrderVO convertToVO(Order order) {
        OrderVO vo = new OrderVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setStatus(order.getStatus());
        vo.setTotalAmount(order.getTotalAmount());
        vo.setCreateTime(order.getCreateTime());
        return vo;
    }
}
