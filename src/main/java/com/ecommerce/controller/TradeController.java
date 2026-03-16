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

    @PostMapping("/orders")
    public Result<Order> createOrder(@RequestHeader("X-User-Id") Long userId,
                                     @RequestBody Map<String, Long> request) {
        Long addressId = request.get("addressId");
        Order order = tradeService.createOrder(userId, addressId);
        return Result.success(order);
    }

    @PostMapping("/payment")
    public Result<Void> payOrder(@RequestHeader("X-User-Id") Long userId,
                                 @RequestBody Map<String, Long> request) {
        Long orderId = request.get("orderId");
        tradeService.payOrder(userId, orderId);
        return Result.success();
    }

    @DeleteMapping("/orders/{id}")
    public Result<Void> cancelOrder(@RequestHeader("X-User-Id") Long userId,
                                    @PathVariable Long id) {
        tradeService.cancelOrder(userId, id);
        return Result.success();
    }
}
