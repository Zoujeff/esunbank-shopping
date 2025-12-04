package com.esunbank.shopping.controller;

import com.esunbank.shopping.common.ApiResponse;
import com.esunbank.shopping.dto.ProductDTO;
import com.esunbank.shopping.entity.Product;
import com.esunbank.shopping.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;


     //查詢所有商品
    @GetMapping
    public ApiResponse<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ApiResponse.success(products);
    }


     //查詢庫存大於零的商品
    @GetMapping("/available")
    public ApiResponse<List<Product>> getAvailableProducts() {
        List<Product> products = productService.getAvailableProducts();
        return ApiResponse.success(products);
    }


    //新增商品
    @PostMapping
    public ApiResponse<Product> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        Product product = productService.createProduct(productDTO);
        return ApiResponse.success("商品新增成功", product);
    }
}
