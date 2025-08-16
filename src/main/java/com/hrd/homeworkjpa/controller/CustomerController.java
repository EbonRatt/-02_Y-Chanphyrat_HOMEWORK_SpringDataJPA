package com.hrd.homeworkjpa.controller;

import com.hrd.homeworkjpa.model.entity.Customer;
import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import com.hrd.homeworkjpa.service.CustomerService;
import com.hrd.homeworkjpa.utils.BaseResponse;
import com.hrd.homeworkjpa.utils.PageResponse;
import com.hrd.homeworkjpa.utils.ResponseAPI;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/v1/customer")
public class CustomerController extends BaseResponse {

    private final CustomerService customerService;

    @GetMapping
    @Operation(summary = "Get paginated list of customers", description = "Retrieves all customers in a paginated format. You can specify the page number, page size, sorting property, and sort direction.")
    public ResponseEntity<ResponseAPI<PageResponse<CustomerResponse>>> getAllCustomers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10")  int size,
            CustomerEnum customerProperty,
            Sort.Direction direction
    ){
        return buildResponse(customerService.getAllCustomers(page, size, customerProperty, direction),"Customer list retrieved successfully.",HttpStatus.OK);
    }

    @GetMapping("/{customer-id}")
    @Operation(summary = "Get customer by ID", description = "Fetches detailed information about a single customer using the provided customer ID")
    public ResponseEntity<ResponseAPI<CustomerResponse>> getCustomerById(@PathVariable(name = "customer-id") Long id) {
        return buildResponse(customerService.getCustomerById(id),"Customer details retrieved successfully.",HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create a new customer", description = "Accepts a valid CustomerRequest object to create a new customer record. Returns the newly created customer's details.")
    public ResponseEntity<ResponseAPI<CustomerResponse>> createNewCustomer(@RequestBody CustomerRequest customerRequest){
        CustomerResponse customerResponse = customerService.createNewCustomer(customerRequest);
        return buildResponse(customerResponse,"Customer has been created successfully.", HttpStatus.CREATED);
    }

    @PutMapping("{customer-id}")
    @Operation(summary = "Update existing customer", description = "Updates the details of an existing customer based on the provided customer ID and request body.")
    public ResponseEntity<ResponseAPI<CustomerResponse>> updateCustomerById(@PathVariable(name = "customer-id") Long id,@RequestBody CustomerRequest customerRequest){
        CustomerResponse customerResponse = customerService.updateCustomerById(id,customerRequest);
        return buildResponse(customerResponse,"Customer has been updated successfully.", HttpStatus.OK);
    }

    @DeleteMapping("{customer-id}")
    @Operation(summary = "Delete customer", description = "Removes a customer record from the system based on the provided customer ID.")
    public ResponseEntity<ResponseAPI<Object>> deleteCustomerById(@PathVariable(name = "customer-id") Long id){
        customerService.deleteCustomerById(id);
        return buildResponse(null,"Customer has been deleted successfully.", HttpStatus.OK);
    }

}
