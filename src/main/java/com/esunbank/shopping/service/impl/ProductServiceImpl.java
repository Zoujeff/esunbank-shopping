package com.esunbank.shopping.service.impl;

import com.esunbank.shopping.dto.ProductDTO;
import com.esunbank.shopping.entity.Product;
import com.esunbank.shopping.repository.ProductRepository;
import com.esunbank.shopping.service.ProductService;
import com.esunbank.shopping.common.XssUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    @Override
    public List<Product> getAvailableProducts() {
        // 查詢庫存大於零的商品
        return productRepository.findByQuantityGreaterThan(0);
    }

    /*@Override
    @Transactional
    public Product createProduct(ProductDTO productDTO) {
        // 新增商品
        StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("sp_InsertProduct")
                .registerStoredProcedureParameter("p_ProductID", String.class, ParameterMode.IN)
                .registerStoredProcedureParameter("p_ProductName", String.class, ParameterMode.IN)
                .registerStoredProcedureParameter("p_Price", Integer.class, ParameterMode.IN)
                .registerStoredProcedureParameter("p_Quantity", Integer.class, ParameterMode.IN)
                .setParameter("p_ProductID", productDTO.getProductId())
                .setParameter("p_ProductName", productDTO.getProductName())
                .setParameter("p_Price", productDTO.getPrice())
                .setParameter("p_Quantity", productDTO.getQuantity());

        query.execute();

        // 回傳新增的商品
        return productRepository.findById(productDTO.getProductId()).orElse(null);
    }*/
    @Override
    @Transactional
    public Product createProduct(ProductDTO productDTO) {
        // XSS 過濾
        String safeProductId = XssUtils.sanitize(productDTO.getProductId());
        String safeProductName = XssUtils.sanitize(productDTO.getProductName());

        // 呼叫 Stored Procedure 新增商品
        StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("sp_InsertProduct")
                .registerStoredProcedureParameter("p_ProductID", String.class, ParameterMode.IN)
                .registerStoredProcedureParameter("p_ProductName", String.class, ParameterMode.IN)
                .registerStoredProcedureParameter("p_Price", Integer.class, ParameterMode.IN)
                .registerStoredProcedureParameter("p_Quantity", Integer.class, ParameterMode.IN)
                .setParameter("p_ProductID", safeProductId)
                .setParameter("p_ProductName", safeProductName)
                .setParameter("p_Price", productDTO.getPrice())
                .setParameter("p_Quantity", productDTO.getQuantity());

        query.execute();

        return productRepository.findById(safeProductId).orElse(null);
    }

}
