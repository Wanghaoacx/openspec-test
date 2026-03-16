package com.ecommerce.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.Result;
import com.ecommerce.model.vo.OrderDetailVO;
import com.ecommerce.model.vo.OrderVO;
import com.ecommerce.service.OrderQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderQueryController {

    private final OrderQueryService orderQueryService;

    @GetMapping("/list")
    public Result<Page<OrderVO>> getOrderList(
            @RequestHeader("X-User-Id") Long userId,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<OrderVO> orders = orderQueryService.getOrderList(userId, status, page, size);
        return Result.success(orders);
    }

    @GetMapping("/{id}")
    public Result<OrderDetailVO> getOrderDetail(@RequestHeader("X-User-Id") Long userId,
                                                  @PathVariable Long id) {
        OrderDetailVO detail = orderQueryService.getOrderDetail(userId, id);
        return Result.success(detail);
    }
}
