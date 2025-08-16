package com.hrd.homeworkjpa.service.impl;

import com.hrd.homeworkjpa.exceptionHandler.CustomerNotFound;
import com.hrd.homeworkjpa.model.entity.Customer;
import com.hrd.homeworkjpa.model.enums.CustomerEnum;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import com.hrd.homeworkjpa.repository.CustomerRepository;
import com.hrd.homeworkjpa.service.CustomerService;
import com.hrd.homeworkjpa.utils.PageResponse;
import com.hrd.homeworkjpa.utils.Pagination;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
@AllArgsConstructor
public class CustomerServiceImp implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public PageResponse<CustomerResponse> getAllCustomers(int page, int size, CustomerEnum customerEnum, Sort.Direction direction) {

        Pagination<Customer> pagination = Pagination.<Customer>builder()
                .currentPage(page)
                .pageSize(size)
                .build();
        Pageable pageable = pagination.getPageable(customerEnum, direction);
        pagination.initPages(customerRepository.findAll(pageable));

        return PageResponse.<CustomerResponse>builder()
                .items(pagination.getItems().stream().map(Customer::toCustomerResponse).toList())
                .pagination(pagination)
                .build();
    }

    @Override
    public CustomerResponse createNewCustomer(CustomerRequest customerRequest) {
        Customer customer = customerRepository.save(customerRequest.mapToEntity());
        return customer.toCustomerResponse();
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> CustomerNotFound.byId(id));
        return customer.toCustomerResponse();
    }

    @Override
    public CustomerResponse updateCustomerById(Long id, CustomerRequest customerRequest) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> CustomerNotFound.byId(id));
        customer.updateFromRequest(customerRequest);
        return customerRepository.save(customer).toCustomerResponse();
    }

    @Override
    public void deleteCustomerById(Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> CustomerNotFound.byId(id));
        customerRepository.delete(customer);
    }
}
