package com.esunbank.shopping.repository;

import com.esunbank.shopping.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

    // 查詢所有商品
    @Procedure(name = "sp_GetAllProducts")
    List<Product> getAllProducts();

    // 查詢庫存大於零的商品
    @Procedure(name = "sp_GetAvailableProducts")
    List<Product> getAvailableProducts();

    // 查詢庫存大於零的商品
    List<Product> findByQuantityGreaterThan(Integer quantity);
}
