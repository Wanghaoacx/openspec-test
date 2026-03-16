package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.model.entity.Cart;
import com.ecommerce.model.vo.CartVO;
import com.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public Result<Cart> addToCart(@RequestHeader("X-User-Id") Long userId,
                                   @RequestBody Map<String, Object> request) {
        Long productId = Long.valueOf(request.get("productId").toString());
        Integer quantity = Integer.valueOf(request.get("quantity").toString());

        Cart cart = cartService.addToCart(userId, productId, quantity);
        return Result.success(cart);
    }

    @GetMapping("/list")
    public Result<List<CartVO>> getCartList(@RequestHeader("X-User-Id") Long userId) {
        List<CartVO> cartList = cartService.getCartList(userId);
        return Result.success(cartList);
    }

    @PutMapping("/{id}")
    public Result<Cart> updateCartQuantity(@RequestHeader("X-User-Id") Long userId,
                                            @PathVariable Long id,
                                            @RequestBody Map<String, Integer> request) {
        Integer quantity = request.get("quantity");
        Cart cart = cartService.updateCartQuantity(userId, id, quantity);
        return Result.success(cart);
    }

    @DeleteMapping("/{id}")
    public Result<Void> removeFromCart(@RequestHeader("X-User-Id") Long userId,
                                        @PathVariable Long id) {
        cartService.removeFromCart(userId, id);
        return Result.success();
    }

    @DeleteMapping("/clear")
    public Result<Void> clearCart(@RequestHeader("X-User-Id") Long userId) {
        cartService.clearCart(userId);
        return Result.success();
    }
}
