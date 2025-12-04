package com.esunbank.shopping.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    @NotBlank(message = "商品編號不能為空")
    private String productId;

    @NotBlank(message = "商品名稱不能為空")
    private String productName;

    @NotNull(message = "售價不能為空")
    @Min(value = 0, message = "售價必須大於等於0")
    private Integer price;

    @NotNull(message = "庫存不能為空")
    @Min(value = 0, message = "庫存必須大於等於0")
    private Integer quantity;
}
