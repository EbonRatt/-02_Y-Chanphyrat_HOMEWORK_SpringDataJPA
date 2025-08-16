package com.hrd.homeworkjpa.model.enums;

import com.hrd.homeworkjpa.utils.Pagination;
import lombok.Getter;

@Getter
public enum CustomerEnum implements Pagination.SortFieldProvider {
    ID("id"),
    NAME("name");
    private final String field;

    CustomerEnum(String field) {
        this.field = field;
    }
}
