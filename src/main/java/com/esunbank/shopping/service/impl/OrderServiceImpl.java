package com.esunbank.shopping.service.impl;

import com.esunbank.shopping.dto.OrderDTO;
import com.esunbank.shopping.dto.OrderResponseDTO;
import com.esunbank.shopping.entity.Order;
import com.esunbank.shopping.entity.OrderDetail;
import com.esunbank.shopping.entity.Product;
import com.esunbank.shopping.repository.OrderDetailRepository;
import com.esunbank.shopping.repository.OrderRepository;
import com.esunbank.shopping.repository.ProductRepository;
import com.esunbank.shopping.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    @Transactional  // 重要！確保交易一致性（題目要求）
    public OrderResponseDTO createOrder(OrderDTO orderDTO) {
        // 1. 產生訂單編號 (格式: Ms + 年月日 + 6位隨機數)
        String orderId = generateOrderId();

        // 2. 計算訂單總金額並建立明細
        int totalPrice = 0;
        List<OrderDetail> orderDetails = new ArrayList<>();
        List<OrderResponseDTO.OrderItemResponseDTO> itemResponses = new ArrayList<>();

        for (OrderDTO.OrderItemDTO item : orderDTO.getItems()) {
            // 查詢商品資訊
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("商品不存在: " + item.getProductId()));

            // 檢查庫存是否足夠
            if (product.getQuantity() < item.getQuantity()) {
                throw new RuntimeException("商品庫存不足: " + product.getProductName()
                        + " (庫存: " + product.getQuantity() + ", 需求: " + item.getQuantity() + ")");
            }

            // 計算單品項總價
            int itemPrice = product.getPrice() * item.getQuantity();
            totalPrice += itemPrice;

            // 建立訂單明細
            OrderDetail detail = new OrderDetail();
            detail.setOrderId(orderId);
            detail.setProductId(item.getProductId());
            detail.setQuantity(item.getQuantity());
            detail.setStandPrice(product.getPrice());
            detail.setItemPrice(itemPrice);
            orderDetails.add(detail);

            // 更新商品庫存
            product.setQuantity(product.getQuantity() - item.getQuantity());
            productRepository.save(product);

            // 建立回應明細
            OrderResponseDTO.OrderItemResponseDTO itemResponse = new OrderResponseDTO.OrderItemResponseDTO();
            itemResponse.setProductId(item.getProductId());
            itemResponse.setProductName(product.getProductName());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setStandPrice(product.getPrice());
            itemResponse.setItemPrice(itemPrice);
            itemResponses.add(itemResponse);
        }

        // 3. 建立訂單主檔
        Order order = new Order();
        order.setOrderId(orderId);
        order.setMemberId(orderDTO.getMemberId());
        order.setPrice(totalPrice);
        order.setPayStatus(0);  // 預設未付款
        order.setCreatedAt(LocalDateTime.now());

        // 4. 儲存訂單和明細
        orderRepository.save(order);
        orderDetailRepository.saveAll(orderDetails);

        // 5. 建立回應
        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(orderId);
        response.setMemberId(orderDTO.getMemberId());
        response.setTotalPrice(totalPrice);
        response.setPayStatus(0);
        response.setCreatedAt(order.getCreatedAt());
        response.setItems(itemResponses);

        return response;
    }

    @Override
    public List<OrderResponseDTO> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        List<OrderResponseDTO> responses = new ArrayList<>();

        for (Order order : orders) {
            responses.add(convertToResponseDTO(order));
        }

        return responses;
    }

    @Override
    public OrderResponseDTO getOrderById(String orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("訂單不存在: " + orderId));
        return convertToResponseDTO(order);
    }

    // 產生訂單編號
    private String generateOrderId() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String dateStr = LocalDateTime.now().format(formatter);
        int randomNum = new Random().nextInt(900000) + 100000;  // 6位隨機數
        return "Ms" + dateStr + randomNum;
    }

    // 轉換為回應 DTO
    private OrderResponseDTO convertToResponseDTO(Order order) {
        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(order.getOrderId());
        response.setMemberId(order.getMemberId());
        response.setTotalPrice(order.getPrice());
        response.setPayStatus(order.getPayStatus());
        response.setCreatedAt(order.getCreatedAt());

        // 查詢訂單明細
        List<OrderDetail> details = orderDetailRepository.findByOrderId(order.getOrderId());
        List<OrderResponseDTO.OrderItemResponseDTO> itemResponses = new ArrayList<>();

        for (OrderDetail detail : details) {
            OrderResponseDTO.OrderItemResponseDTO itemResponse = new OrderResponseDTO.OrderItemResponseDTO();
            itemResponse.setProductId(detail.getProductId());
            itemResponse.setQuantity(detail.getQuantity());
            itemResponse.setStandPrice(detail.getStandPrice());
            itemResponse.setItemPrice(detail.getItemPrice());

            // 查詢商品名稱
            productRepository.findById(detail.getProductId())
                    .ifPresent(product -> itemResponse.setProductName(product.getProductName()));

            itemResponses.add(itemResponse);
        }

        response.setItems(itemResponses);
        return response;
    }
}
