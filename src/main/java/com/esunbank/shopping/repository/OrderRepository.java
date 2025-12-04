package com.esunbank.shopping.repository;

import com.esunbank.shopping.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {

    // 依會員編號查詢訂單
    List<Order> findByMemberId(Integer memberId);
}
