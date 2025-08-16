package com.hrd.homeworkjpa.controller;

import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.enums.ProductEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.reponse.ProductResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import com.hrd.homeworkjpa.model.request.ProductRequest;
import com.hrd.homeworkjpa.service.ProductService;
import com.hrd.homeworkjpa.utils.BaseResponse;
import com.hrd.homeworkjpa.utils.PageResponse;
import com.hrd.homeworkjpa.utils.ResponseAPI;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/product")
public class ProductController extends BaseResponse {
    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Get paginated list of products", description = "Retrieves a list of products in paginated format. You can specify the page number, page size, sorting property (from ProductProperty enum), and sort direction.")
    public ResponseEntity<ResponseAPI<PageResponse<ProductResponse>>> getAllCustomers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10")  int size,
            ProductEnum productProperty,
            Sort.Direction direction
    ){
        return buildResponse(productService.getAllProduct(page, size, productProperty, direction),"Product list retrieved successfully.", HttpStatus.OK);
    }

    @GetMapping("/{product-id}")
    @Operation(summary = "Get product by ID", description = "Retrieves the details of a product using the specified product ID.")
    public ResponseEntity<ResponseAPI<ProductResponse>> getCustomerById(@PathVariable(name = "product-id") Long id) {
        return buildResponse(productService.getProductById(id),"Product details retrieved successfully.",HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create a new product", description = "Creates a new product record in the system using the provided ProductRequest enum) payload. Returns the details of the newly created product.")
    public ResponseEntity<ResponseAPI<ProductResponse>> createNewCustomer(@RequestBody ProductRequest productRequest){
        ProductResponse productResponse = productService.createNewProduct(productRequest);
        return buildResponse(productResponse,"Product has been created successfully.", HttpStatus.CREATED);
    }

    @PutMapping("{product-id}")
    @Operation(summary = "Update existing product", description = "Updates the details of an existing product using the provided product ID and ProductRequest payload")
    public ResponseEntity<ResponseAPI<ProductResponse>> updateCustomerById(@PathVariable(name = "product-id") Long id,@RequestBody ProductRequest productRequest){
        ProductResponse productResponse = productService.updateProductById(id,productRequest);
        return buildResponse(productResponse,"Product has been updated successfully.", HttpStatus.OK);
    }

    @DeleteMapping("{product-id}")
    @Operation(summary = "Delete product", description = "Deletes an existing product from the system using the specified product ID.")
    public ResponseEntity<ResponseAPI<Object>> deleteCustomerById(@PathVariable(name = "product-id") Long id){
        productService.deleteProductById(id);
        return buildResponse(null,"Product has been deleted successfully.", HttpStatus.OK);
    }
}
