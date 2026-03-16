package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{id}/ship")
    public Result<Void> shipOrder(@PathVariable Long id) {
        orderService.shipOrder(id);
        return Result.success();
    }

    @PostMapping("/{id}/confirm")
    public Result<Void> confirmReceipt(@RequestHeader("X-User-Id") Long userId,
                                        @PathVariable Long id) {
        orderService.confirmReceipt(userId, id);
        return Result.success();
    }
}
