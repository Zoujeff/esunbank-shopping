package com.esunbank.shopping.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO {

    private String orderId;
    private Integer memberId;
    private Integer totalPrice;
    private Integer payStatus;
    private LocalDateTime createdAt;
    private List<OrderItemResponseDTO> items;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemResponseDTO {
        private String productId;
        private String productName;
        private Integer quantity;
        private Integer standPrice;
        private Integer itemPrice;
    }
}
