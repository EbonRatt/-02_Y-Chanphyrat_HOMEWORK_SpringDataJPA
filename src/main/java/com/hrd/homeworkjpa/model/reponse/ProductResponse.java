package com.hrd.homeworkjpa.model.reponse;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        BigDecimal unitPrice,
        String description
) {
}
