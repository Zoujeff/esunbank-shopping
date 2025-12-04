package com.esunbank.shopping.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "OrderDetail")
public class OrderDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OrderItemSN")
    private Integer orderItemSn;

    @Column(name = "OrderID", nullable = false, length = 20)
    private String orderId;

    @Column(name = "ProductID", nullable = false, length = 10)
    private String productId;

    @Column(name = "Quantity", nullable = false)
    private Integer quantity;

    @Column(name = "StandPrice", nullable = false)
    private Integer standPrice;

    @Column(name = "ItemPrice", nullable = false)
    private Integer itemPrice;

    //多個明細屬於一個訂單
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OrderID", insertable = false, updatable = false)
    private Order order;

    //明細對應商品
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ProductID", insertable = false, updatable = false)
    private Product product;
}
