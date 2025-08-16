package com.hrd.homeworkjpa.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Builder
@Table(name = "order_Items")
public class OrderProduct {

    @EmbeddedId
    @Builder.Default
    private OrderProductsId orderProductsId = new OrderProductsId();

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne
    @MapsId("productId")
    @JoinColumn(name = "product_id")
    private Product products;

    @ManyToOne
    @MapsId("orderId")
    @JoinColumn(name = "order_id")
    private Order orders;

}
