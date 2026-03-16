package com.ecommerce.service;

import com.ecommerce.model.entity.Cart;
import com.ecommerce.model.vo.CartVO;

import java.util.List;

public interface CartService {

    Cart addToCart(Long userId, Long productId, Integer quantity);

    List<CartVO> getCartList(Long userId);

    Cart updateCartQuantity(Long userId, Long cartId, Integer quantity);

    void removeFromCart(Long userId, Long cartId);

    void clearCart(Long userId);
}
