package com.hrd.homeworkjpa.exceptionHandler;

public class ProductNotFound extends RuntimeException {
  public ProductNotFound(String message) {
    super(message);
  }
}
