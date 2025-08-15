package com.hrd.homeworkjpa.model.reponse;

import com.hrd.homeworkjpa.model.entity.CustomerAccount;
import com.hrd.homeworkjpa.model.entity.Order;
import lombok.Data;

import java.util.List;

public record CustomerResponse(
         Long id,
         String name,
         String address,
         String phoneNumber,
         CustomerAccountResponse customerAccount,
         List<Order> orders
) {

}
