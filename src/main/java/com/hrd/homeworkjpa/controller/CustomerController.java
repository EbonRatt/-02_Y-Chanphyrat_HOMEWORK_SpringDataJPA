package com.hrd.homeworkjpa.controller;

import com.hrd.homeworkjpa.model.entity.Customer;
import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import com.hrd.homeworkjpa.service.CustomerService;
import com.hrd.homeworkjpa.utils.BaseResponse;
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
    public ResponseEntity<List<Customer>> getAllCustomers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10")  int size,
            CustomerEnum customerProperty,
            Sort.Direction direction
    ){
        customerService.getAllCustomers(page, size, customerProperty, direction);
        return null;
    }

    @PostMapping
    @Operation(summary = "Create a new customer", description = "Accepts a valid CustomerRequest object to create a new customer record. Returns the newly created customer's details.")
    public ResponseEntity<ResponseAPI<CustomerResponse>> createNewCustomer(@RequestBody CustomerRequest customerRequest){
        CustomerResponse customerResponse = customerService.createNewCustomer(customerRequest);
        return buildResponse(customerResponse,"Create Customer Succfully!", HttpStatus.CREATED);
    }
}
