package com.hrd.homeworkjpa.exceptionHandler;

public class CustomerNotFound extends RuntimeException {
  public CustomerNotFound(String message) {
    super(message);
  }
}
