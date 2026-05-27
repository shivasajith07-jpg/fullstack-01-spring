package com.unnathy.learning_fullstack.customer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "item_line", schema = "public")
@Data
public class ItemLine {
    @Id
    private int id;

    @Column(name = "reg_no")
    private String registrationNumber;

    @Column(name = "sale_date")
    private LocalDate saleDate;

    @Column(name = "machine_no")
    private String machineNumber;

    @Column(name = "customer_id")
    private int customerId;

    @Column(name = "machine_id")
    private int machineId;

}


