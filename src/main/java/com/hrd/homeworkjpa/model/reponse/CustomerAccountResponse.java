package com.hrd.homeworkjpa.model.reponse;

import jakarta.persistence.Column;

public record CustomerAccountResponse(
        Long id,
        String userName,
        String password,
        Boolean isActive
) {
}
