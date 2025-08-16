package com.hrd.homeworkjpa.model.request;

public record OrderRequest (
        Integer quantity,
        Long productId
){

}