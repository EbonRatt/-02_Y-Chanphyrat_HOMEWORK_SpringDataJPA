package com.hrd.homeworkjpa.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class BaseResponse<T> extends ResponseEntity<<ResponseAPI<T>>{

public BaseResponse(T data, String message, HttpStatus status) {
    super(new ResponseAPI<>(data, message, status.value()), status);
}
    
}
