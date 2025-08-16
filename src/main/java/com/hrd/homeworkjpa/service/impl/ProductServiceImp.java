package com.hrd.homeworkjpa.service.impl;

import com.hrd.homeworkjpa.exceptionHandler.CustomerNotFound;
import com.hrd.homeworkjpa.exceptionHandler.ProductNotFound;
import com.hrd.homeworkjpa.model.entity.Customer;
import com.hrd.homeworkjpa.model.entity.Product;
import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.enums.ProductEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.reponse.ProductResponse;
import com.hrd.homeworkjpa.model.request.ProductRequest;
import com.hrd.homeworkjpa.repository.ProductRepository;
import com.hrd.homeworkjpa.service.ProductService;
import com.hrd.homeworkjpa.utils.PageResponse;
import com.hrd.homeworkjpa.utils.Pagination;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public PageResponse<ProductResponse> getAllProduct(int page, int size, ProductEnum productEnum, Sort.Direction direction) {
        Pagination<Product> pagination = Pagination.<Product>builder()
                .currentPage(page)
                .pageSize(size)
                .build();
        Pageable pageable = pagination.getPageable(productEnum, direction);
        pagination.initPages(productRepository.findAll(pageable));

        return PageResponse.<ProductResponse>builder()
                .items(pagination.getItems().stream().map(Product::toProductResponse).toList())
                .pagination(pagination)
                .build();
    }

    @Override
    public ProductResponse createNewProduct(ProductRequest productRequest) {
        Product product = productRepository.save(productRequest.mapToEntity());
        return product.toProductResponse();
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> ProductNotFound.byId(id));
        return product.toProductResponse();
    }

    @Override
    public ProductResponse updateProductById(Long id, ProductRequest productRequest) {
        Product product = productRepository.findById(id).orElseThrow(() -> ProductNotFound.byId(id));
        product.updateFromRequest(productRequest);
        return productRepository.save(product).toProductResponse();
    }

    @Override
    public void deleteProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> ProductNotFound.byId(id));
        productRepository.delete(product);
    }
}
