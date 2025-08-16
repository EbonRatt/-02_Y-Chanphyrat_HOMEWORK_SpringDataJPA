package com.hrd.homeworkjpa.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ResponseAPI<T>  {

    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T payload;

    private HttpStatus httpStatus;

    @Builder.Default
    private LocalDateTime localDateTime = LocalDateTime.now();


}
