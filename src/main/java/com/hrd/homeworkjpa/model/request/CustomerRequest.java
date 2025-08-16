package com.hrd.homeworkjpa.model.request;

import com.hrd.homeworkjpa.model.entity.Customer;
import com.hrd.homeworkjpa.model.entity.CustomerAccount;


public record CustomerRequest(
        String name,
        String address,
        String phoneNumber,
        String username,
        String password
) {
    public CustomerAccountRequest customerAccountRequest() {
        return new CustomerAccountRequest(this.username, this.password);
    }

    public Customer mapToEntity() {
        Customer customer = Customer.builder()
                .name(this.name)
                .address(this.address)
                .phoneNumber(this.phoneNumber)
                .build();

        CustomerAccount account = CustomerAccount.builder()
                .userName(this.username)
                .password(this.password)
                .isActive(true)
                .build();

        account.setCustomer(customer);
        customer.setCustomerAccount(account);

        return customer;
    }
}
