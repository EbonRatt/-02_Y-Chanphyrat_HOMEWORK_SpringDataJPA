package com.hrd.homeworkjpa.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public abstract class BaseResponse {

    public <T> ResponseEntity<ResponseAPI<T>> buildResponse(
            T payload,
            String message,
            HttpStatus status
    ) {
        ResponseAPI<T> body = ResponseAPI.<T>builder()
                .message(message != null ? message : "")
                .payload(payload)
                .build();

        return ResponseEntity.status(status).body(body);
    }

}
