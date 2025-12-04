package com.esunbank.shopping.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "`Order`")
public class Order {

    @Id
    @Column(name = "OrderID", length = 20)
    private String orderId;

    @Column(name = "MemberID", nullable = false)
    private Integer memberId;

    @Column(name = "Price", nullable = false)
    private Integer price;

    @Column(name = "PayStatus", nullable = false)
    private Integer payStatus;  // 0:未付款, 1:已付款

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    //一個訂單有多個訂單明細
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderDetail> orderDetails;
}
