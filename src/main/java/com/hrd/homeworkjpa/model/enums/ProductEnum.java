package com.hrd.homeworkjpa.model.enums;

import com.hrd.homeworkjpa.utils.Pagination;
import lombok.Getter;

@Getter
public enum ProductEnum implements Pagination.SortFieldProvider {
    ID("id"),
    NAME("name"),
    UNIT_PRICE("unitPrice");

    private final String field;

    ProductEnum(String field) {
        this.field = field;
    }

}
