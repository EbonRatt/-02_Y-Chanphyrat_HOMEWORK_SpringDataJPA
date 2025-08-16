package com.hrd.homeworkjpa.model.reponse;

import com.hrd.homeworkjpa.model.enums.OrderEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long orderId,
        LocalDateTime orderDate,
        BigDecimal totalAmount,
        OrderEnum status,
        CustomerResponse customerResponse,
        List<ProductResponse> productResponse
) {
}
