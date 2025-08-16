package com.hrd.homeworkjpa.service;


import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.enums.ProductEnum;
import com.hrd.homeworkjpa.model.reponse.ProductResponse;
import com.hrd.homeworkjpa.model.request.ProductRequest;
import com.hrd.homeworkjpa.utils.PageResponse;
import org.springframework.data.domain.Sort;

public interface ProductService {

    PageResponse<ProductResponse> getAllProduct(int page, int size, ProductEnum productEnum, Sort.Direction direction);

    ProductResponse createNewProduct(ProductRequest productRequest);

    ProductResponse getProductById(Long id);

    ProductResponse updateProductById(Long id, ProductRequest productRequest);

    void deleteProductById(Long id);
}
