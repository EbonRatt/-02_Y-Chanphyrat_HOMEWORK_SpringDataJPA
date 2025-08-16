package com.hrd.homeworkjpa.model.enums;

import com.hrd.homeworkjpa.utils.Pagination;
import lombok.Getter;

@Getter
public enum OrderEnum implements Pagination.SortFieldProvider{
    PENDING("pending"),
    PAID("paid"),
    SHIPPED("shipped"),
    CANCELLED("cancelled");

    private final String field;

    OrderEnum(String field) {
        this.field = field;
    }
}
