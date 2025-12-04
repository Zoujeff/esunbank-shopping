package com.esunbank.shopping.repository;

import com.esunbank.shopping.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {

    // 依訂單編號查詢明細
    List<OrderDetail> findByOrderId(String orderId);
}
