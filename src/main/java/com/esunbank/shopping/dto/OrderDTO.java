package com.esunbank.shopping.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {

    @NotNull(message = "會員編號不能為空")
    private Integer memberId;

    @NotNull(message = "訂單明細不能為空")
    private List<OrderItemDTO> items;

    //訂單明細項目
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemDTO {

        @NotNull(message = "商品編號不能為空")
        private String productId;

        @NotNull(message = "數量不能為空")
        @Min(value = 1, message = "數量必須大於0")
        private Integer quantity;
    }
}
