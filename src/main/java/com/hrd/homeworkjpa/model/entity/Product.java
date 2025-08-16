package com.hrd.homeworkjpa.model.entity;

import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.reponse.ProductResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import com.hrd.homeworkjpa.model.request.OrderRequest;
import com.hrd.homeworkjpa.model.request.ProductRequest;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @Column(length = 100, unique = true, nullable = false)
    private String name;

    @Column(name = "unit_price", precision = 9, scale = 2)
    private BigDecimal unitPrice;

    @Column(columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "products")
    private List<OrderProduct> products;

    public ProductResponse toProductResponse(){
        return new ProductResponse(this.id,this.name,this.unitPrice,this.description);
    }

    public void updateFromRequest(ProductRequest request) {
        this.name = request.name();
        this.unitPrice = request.unitPrice();
        this.description = request.description();
    }


}
