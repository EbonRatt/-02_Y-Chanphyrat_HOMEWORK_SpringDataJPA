package com.hrd.homeworkjpa.service.impl;

import com.hrd.homeworkjpa.model.entity.Customer;
import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import com.hrd.homeworkjpa.repository.CustomerRepository;
import com.hrd.homeworkjpa.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerServiceImp implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Page<CustomerResponse> getAllCustomers(int page, int size, CustomerEnum customerEnum, Sort.Direction direction) {
        Sort sort = Sort.by(direction,customerEnum.name());
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<Customer> customerPage = customerRepository.findAll(pageable);
        System.out.println(customerPage);
        return null;
    }

    @Override
    public CustomerResponse createNewCustomer(CustomerRequest customerRequest) {
        Customer customer = customerRepository.save(customerRequest.mapToEntity());

        return customer.toCustomerResponse();
    }
}
