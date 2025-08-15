package com.hrd.homeworkjpa.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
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
}
