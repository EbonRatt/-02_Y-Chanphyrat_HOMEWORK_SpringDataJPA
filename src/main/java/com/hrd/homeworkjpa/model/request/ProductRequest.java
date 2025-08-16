package com.hrd.homeworkjpa.model.request;

import com.hrd.homeworkjpa.model.entity.Product;

import java.math.BigDecimal;

public record ProductRequest (
        String name,
        BigDecimal unitPrice,
        String description
){
    public Product mapToEntity (){
        return Product.builder()
                .name(this.name)
                .unitPrice(this.unitPrice)
                .description(this.description)
                .build();
    }
}