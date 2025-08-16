package com.hrd.homeworkjpa.model.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.hrd.homeworkjpa.model.reponse.CustomerResponse;
import com.hrd.homeworkjpa.model.request.CustomerRequest;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Builder
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    @Column(unique = true,nullable = false,length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(name = "phone_number",length = 10,unique = true)
    private String phoneNumber;

    @OneToOne(cascade = CascadeType.ALL,mappedBy = "customer",optional = false)
    private CustomerAccount customerAccount;

    @OneToMany(mappedBy = "customer")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<Order> orders;

    public CustomerResponse toCustomerResponse(){
        return new CustomerResponse(this.id,this.name,this.address,this.phoneNumber,this.customerAccount.getUserName(),this.customerAccount.getPassword(),this.customerAccount.getIsActive());
    }

    public void updateFromRequest(CustomerRequest request) {
        this.name = request.name();
        this.address = request.address();
        this.phoneNumber = request.phoneNumber();
        this.customerAccount.updateFromRequest(request.customerAccountRequest());
    }


}
