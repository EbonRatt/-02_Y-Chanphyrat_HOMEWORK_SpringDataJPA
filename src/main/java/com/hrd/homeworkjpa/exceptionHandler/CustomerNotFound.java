package com.hrd.homeworkjpa.exceptionHandler;

public class CustomerNotFound extends RuntimeException {
    public CustomerNotFound(String message) {
        super(message);
    }

    public static CustomerNotFound byId(Long id) {
        return new CustomerNotFound("Customer Id " + id + " Not Found!");
    }
}
