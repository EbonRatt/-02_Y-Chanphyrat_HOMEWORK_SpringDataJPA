package com.hrd.homeworkjpa.model.entity;

import com.hrd.homeworkjpa.model.reponse.CustomerAccountResponse;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerAccountRequest;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Builder
@Getter
@Entity
@Table(name = "customer_accounts")
public class CustomerAccount {

    @Id
    @Column(name = "customer_accounts_id")
    private Long id;

    @Column(name = "username",unique = true,length = 100,nullable = false)
    private String userName;

    @Column(length = 10,nullable = false)
    private String password;

    @Column(name = "is_active")
    private Boolean isActive;

    @MapsId
    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public CustomerAccountResponse toCustomerAccountResponse(){
        return new CustomerAccountResponse(this.id,this.userName,this.password,this.isActive);
    }

    public void updateFromRequest(CustomerAccountRequest request) {
        this.setUserName(request.username());
        this.setPassword(request.password());
    }

}
