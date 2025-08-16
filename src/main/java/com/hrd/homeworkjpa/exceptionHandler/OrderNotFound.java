package com.hrd.homeworkjpa.exceptionHandler;

public class OrderNotFound extends RuntimeException {
  public OrderNotFound(String message) {
    super(message);
  }
}
