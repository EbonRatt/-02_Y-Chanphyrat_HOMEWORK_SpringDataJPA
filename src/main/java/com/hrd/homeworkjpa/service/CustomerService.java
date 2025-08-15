package com.hrd.homeworkjpa.service;

import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

public interface CustomerService {
    Page<CustomerResponse> getAllCustomers(int page, int size, CustomerEnum customerEnum, Sort.Direction direction);
    CustomerResponse createNewCustomer(CustomerRequest customerRequest);
}
