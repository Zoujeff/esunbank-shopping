package com.esunbank.shopping.controller;

import com.esunbank.shopping.common.ApiResponse;
import com.esunbank.shopping.dto.OrderDTO;
import com.esunbank.shopping.dto.OrderResponseDTO;
import com.esunbank.shopping.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 建立訂單
     * POST /api/orders
     */
    @PostMapping
    public ApiResponse<OrderResponseDTO> createOrder(@Valid @RequestBody OrderDTO orderDTO) {
        try {
            OrderResponseDTO response = orderService.createOrder(orderDTO);
            return ApiResponse.success("訂單建立成功", response);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 查詢所有訂單
     * GET /api/orders
     */
    @GetMapping
    public ApiResponse<List<OrderResponseDTO>> getAllOrders() {
        List<OrderResponseDTO> orders = orderService.getAllOrders();
        return ApiResponse.success(orders);
    }

    /**
     * 依訂單編號查詢
     * GET /api/orders/{orderId}
     */
    @GetMapping("/{orderId}")
    public ApiResponse<OrderResponseDTO> getOrderById(@PathVariable String orderId) {
        try {
            OrderResponseDTO order = orderService.getOrderById(orderId);
            return ApiResponse.success(order);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}
