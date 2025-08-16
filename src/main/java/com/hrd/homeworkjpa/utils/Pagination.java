package com.hrd.homeworkjpa.utils;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Locale;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Pagination<T>{

    private Integer totalElements;
    private Integer currentPage;
    private Integer pageSize;
    private Integer totalPages;

    @JsonIgnore
    private List<T> items;


    public void initPages(Page<T> page){
         this.totalElements = Math.toIntExact(page.getTotalElements());
         this.currentPage =  currentPage - 1;
         this.totalPages = page.getTotalPages();
         this.items  = page.getContent();
    }

    public <T extends Enum<T> & SortFieldProvider> Pageable getPageable(T enumValue, Sort.Direction direction){
        Sort sort = Sort.by(direction,enumValue.getField());
        return PageRequest.of(this.currentPage - 1,this.pageSize,sort);
    }

    public interface SortFieldProvider {
        String getField();
    }
}


