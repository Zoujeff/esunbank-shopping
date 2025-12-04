package com.esunbank.shopping.service;

import com.esunbank.shopping.dto.OrderDTO;
import com.esunbank.shopping.dto.OrderResponseDTO;
import java.util.List;

public interface OrderService {

    // 建立訂單
    OrderResponseDTO createOrder(OrderDTO orderDTO);

    // 查詢所有訂單
    List<OrderResponseDTO> getAllOrders();

    // 依訂單編號查詢
    OrderResponseDTO getOrderById(String orderId);
}
