package com.unnathy.learning_fullstack.customer;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "machine", schema = "public")
@Data
public class Machine {
    @Id
    private int id;
    private String type;
    private String model;


}
