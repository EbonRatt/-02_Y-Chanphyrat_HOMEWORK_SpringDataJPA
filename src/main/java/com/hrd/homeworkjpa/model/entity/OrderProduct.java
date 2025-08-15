package com.hrd.homeworkjpa.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "order_Items")
public class OrderProduct {

    @EmbeddedId
    private OrderProductsId orderProductsId;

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
