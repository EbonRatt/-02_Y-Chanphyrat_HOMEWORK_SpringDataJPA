package com.hrd.homeworkjpa.model.request;

import com.hrd.homeworkjpa.model.entity.CustomerAccount;

public record CustomerAccountRequest (
        String username,
        String password
){

    public CustomerAccount mapToEntity(){
        return new CustomerAccount(null,this.username,this.password,true ,null);
    }


}
