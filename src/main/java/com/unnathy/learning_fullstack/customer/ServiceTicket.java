package com.unnathy.learning_fullstack.customer;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "service_Ticket", schema = "public")
@Data
public class ServiceTicket {
    @Id
    public int id;
    public String issue;

    @Column(name = "report_date")
    public LocalDate date;

    @Column(name = "status")
    public String Status;

    @Column(name = "assigned_to")
    public String assignedTo;

    @Column(name = "machine_id")
    public int machineId;
}