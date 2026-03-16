package com.ecommerce.service;

import com.ecommerce.model.entity.ProductCategory;

import java.util.List;

public interface ProductCategoryService {

    ProductCategory addCategory(ProductCategory category);

    List<ProductCategory> getAllCategories();

    ProductCategory getCategoryById(Long id);

    ProductCategory updateCategory(Long id, ProductCategory category);

    void deleteCategory(Long id);
}
