package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.model.dto.ProductRequest;
import com.ecommerce.model.entity.Product;

public interface ProductService {

    Product addProduct(ProductRequest request);

    Page<Product> getProducts(int page, int size, String keyword, Long categoryId);

    Product getProductById(Long id);

    Product updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);

    boolean deductStock(Long productId, Integer quantity);

    void rollbackStock(Long productId, Integer quantity);
}
