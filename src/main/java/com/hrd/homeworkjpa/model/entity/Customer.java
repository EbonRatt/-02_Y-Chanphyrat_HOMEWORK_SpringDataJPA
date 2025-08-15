package com.hrd.homeworkjpa.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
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
    private List<Order> orders;
}
