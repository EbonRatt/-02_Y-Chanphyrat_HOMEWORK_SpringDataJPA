package com.hrd.homeworkjpa.exceptionHandler;

public class OrderNotFound extends RuntimeException {
    public OrderNotFound(String message) {
        super(message);
    }

    public static OrderNotFound byId(Long id) {
        return new OrderNotFound("Order Id " + id + " Not Found!");
    }
}
