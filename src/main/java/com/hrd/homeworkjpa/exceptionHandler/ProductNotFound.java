package com.hrd.homeworkjpa.exceptionHandler;

public class ProductNotFound extends RuntimeException {
    public ProductNotFound(String message) {
        super(message);
    }

    public static ProductNotFound byId(Long id) {
        return new ProductNotFound("Product Id " + id + " Not Found!");
    }
}
