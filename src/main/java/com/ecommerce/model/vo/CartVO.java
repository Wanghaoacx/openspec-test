package com.ecommerce.model.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartVO {

    private Long cartId;
    private Long productId;
    private String productName;
    private BigDecimal productPrice;
    private String imageUrl;
    private Integer quantity;
    private Integer stock;
    private boolean stockInsufficient;
}
