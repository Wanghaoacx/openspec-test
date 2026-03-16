package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.model.entity.ProductCategory;
import com.ecommerce.service.ProductCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class ProductCategoryController {

    private final ProductCategoryService categoryService;

    @PostMapping
    public Result<ProductCategory> addCategory(@Valid @RequestBody ProductCategory category) {
        ProductCategory result = categoryService.addCategory(category);
        return Result.success(result);
    }

    @GetMapping
    public Result<List<ProductCategory>> getAllCategories() {
        List<ProductCategory> categories = categoryService.getAllCategories();
        return Result.success(categories);
    }

    @GetMapping("/{id}")
    public Result<ProductCategory> getCategoryById(@PathVariable Long id) {
        ProductCategory category = categoryService.getCategoryById(id);
        if (category == null) {
            return Result.error("分类不存在");
        }
        return Result.success(category);
    }

    @PutMapping("/{id}")
    public Result<ProductCategory> updateCategory(@PathVariable Long id,
                                                   @Valid @RequestBody ProductCategory category) {
        ProductCategory result = categoryService.updateCategory(id, category);
        return Result.success(result);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return Result.success();
    }
}
