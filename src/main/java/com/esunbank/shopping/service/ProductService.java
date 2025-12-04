package com.esunbank.shopping.service;

import com.esunbank.shopping.dto.ProductDTO;
import com.esunbank.shopping.entity.Product;
import java.util.List;

public interface ProductService {

    // 查詢所有商品
    List<Product> getAllProducts();

    // 查詢庫存大於零的商品
    List<Product> getAvailableProducts();

    // 新增商品
    Product createProduct(ProductDTO productDTO);
}
