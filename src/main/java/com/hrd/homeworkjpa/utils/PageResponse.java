package com.hrd.homeworkjpa.utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@Builder
@NoArgsConstructor
@Data
public class PageResponse<T> {
    private List<T> items;
    private Pagination<?> pagination;
}
