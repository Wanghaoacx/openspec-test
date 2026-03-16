package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ecommerce.model.entity.Cart;
import com.ecommerce.model.entity.Product;
import com.ecommerce.model.vo.CartVO;
import com.ecommerce.repository.CartMapper;
import com.ecommerce.repository.ProductMapper;
import com.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartMapper cartMapper;
    private final ProductMapper productMapper;

    @Override
    public Cart addToCart(Long userId, Long productId, Integer quantity) {
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new RuntimeException("商品不存在");
        }

        if (product.getStatus() != 1) {
            throw new RuntimeException("商品已下架");
        }

        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        wrapper.eq(Cart::getProductId, productId);
        Cart existingCart = cartMapper.selectOne(wrapper);

        if (existingCart != null) {
            existingCart.setQuantity(existingCart.getQuantity() + quantity);
            existingCart.setUpdateTime(LocalDateTime.now());
            cartMapper.updateById(existingCart);
            return existingCart;
        }

        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setProductId(productId);
        cart.setQuantity(quantity);
        cart.setCreateTime(LocalDateTime.now());
        cart.setUpdateTime(LocalDateTime.now());
        cartMapper.insert(cart);
        return cart;
    }

    @Override
    public List<CartVO> getCartList(Long userId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        wrapper.orderByDesc(Cart::getCreateTime);
        List<Cart> carts = cartMapper.selectList(wrapper);

        List<CartVO> cartVOList = new ArrayList<>();
        for (Cart cart : carts) {
            Product product = productMapper.selectById(cart.getProductId());
            if (product == null) {
                continue;
            }

            CartVO cartVO = new CartVO();
            cartVO.setCartId(cart.getId());
            cartVO.setProductId(product.getId());
            cartVO.setProductName(product.getName());
            cartVO.setProductPrice(product.getPrice());
            cartVO.setImageUrl(product.getImageUrl());
            cartVO.setQuantity(cart.getQuantity());
            cartVO.setStock(product.getStock());
            cartVO.setStockInsufficient(product.getStock() < cart.getQuantity());
            cartVOList.add(cartVO);
        }

        return cartVOList;
    }

    @Override
    @Transactional
    public Cart updateCartQuantity(Long userId, Long cartId, Integer quantity) {
        Cart cart = getCartById(userId, cartId);
        if (cart == null) {
            throw new RuntimeException("购物车记录不存在");
        }

        if (quantity == 0) {
            cartMapper.deleteById(cartId);
            return null;
        }

        cart.setQuantity(quantity);
        cart.setUpdateTime(LocalDateTime.now());
        cartMapper.updateById(cart);
        return cart;
    }

    @Override
    public void removeFromCart(Long userId, Long cartId) {
        Cart cart = getCartById(userId, cartId);
        if (cart == null) {
            throw new RuntimeException("购物车记录不存在");
        }
        cartMapper.deleteById(cartId);
    }

    @Override
    public void clearCart(Long userId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        cartMapper.delete(wrapper);
    }

    private Cart getCartById(Long userId, Long cartId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        wrapper.eq(Cart::getId, cartId);
        return cartMapper.selectOne(wrapper);
    }
}
