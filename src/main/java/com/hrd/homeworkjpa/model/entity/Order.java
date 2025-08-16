package com.hrd.homeworkjpa.model.entity;

import com.hrd.homeworkjpa.model.enums.OrderEnum;
import com.hrd.homeworkjpa.model.reponse.OrderResponse;
import com.hrd.homeworkjpa.model.reponse.ProductResponse;
import com.hrd.homeworkjpa.model.request.OrderRequest;
import com.hrd.homeworkjpa.model.request.ProductRequest;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Builder
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderEnum status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "orders")
    private List<OrderProduct> orders;

    public OrderResponse toOrderResponse(){
        return new OrderResponse(this.id,this.orderDate,this.totalAmount,this.status,null,null);
    }

    public void updateFromRequest(OrderEnum request) {
        this.status = request;
    }
}
