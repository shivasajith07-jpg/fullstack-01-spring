package com.unnathy.learning_fullstack.customer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "customer_RL", schema = "public")
@Data
public class Customer {
    @Id
    private int id;

    @Column(name = "area")
    private String area;

    @Column(name = "customer_name")
    private String name;

    @Column(name = "ph_no")
    private String phone_number;

}
