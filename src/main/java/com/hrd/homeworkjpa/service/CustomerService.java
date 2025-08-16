package com.hrd.homeworkjpa.service;

import com.hrd.homeworkjpa.model.entity.Customer;
import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import com.hrd.homeworkjpa.utils.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CustomerService {
    PageResponse<CustomerResponse> getAllCustomers(int page, int size, CustomerEnum customerEnum, Sort.Direction direction);

    CustomerResponse createNewCustomer(CustomerRequest customerRequest);

    CustomerResponse getCustomerById(Long id);

    CustomerResponse updateCustomerById(Long id, CustomerRequest customerRequest);

    void deleteCustomerById(Long id);
}
