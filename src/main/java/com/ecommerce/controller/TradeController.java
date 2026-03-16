package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.model.entity.Order;
import com.ecommerce.service.TradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/trade")
@RequiredArgsConstructor
public class TradeController {

    private final TradeService tradeService;

    /**
     * Create order - creates order and deducts inventory
     */
    @PostMapping("/orders")
    public Result<Order> createOrder(@RequestHeader("X-User-Id") Long userId,
                                     @RequestBody Map<String, Long> request) {
        Long addressId = request.get("addressId");
        Order order = tradeService.createOrder(userId, addressId);
        return Result.success(order);
    }

    /**
     * Query order status - for frontend polling
     */
    @GetMapping("/orders/{orderId}/status")
    public Result<Integer> getOrderStatus(@PathVariable Long orderId) {
        Integer status = tradeService.getOrderStatus(orderId);
        return Result.success(status);
    }

    /**
     * Pay order - called by frontend after order is created
     */
    @PostMapping("/payment")
    public Result<Void> payOrder(@RequestHeader("X-User-Id") Long userId,
                                 @RequestBody Map<String, Long> request) {
        Long orderId = request.get("orderId");
        tradeService.payOrder(userId, orderId);
        return Result.success();
    }

    /**
     * Cancel order - only for unpaid orders
     */
    @DeleteMapping("/orders/{id}")
    public Result<Void> cancelOrder(@RequestHeader("X-User-Id") Long userId,
                                    @PathVariable Long id) {
        tradeService.cancelOrder(userId, id);
        return Result.success();
    }
}
