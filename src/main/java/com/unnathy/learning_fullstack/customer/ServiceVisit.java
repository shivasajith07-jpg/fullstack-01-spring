package com.unnathy.learning_fullstack.customer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "ServiceVisit",schema = "public")
@Data public class ServiceVisit {
    @Id
    public int id;

    @Column(name = "check_in_time")
    public LocalDateTime checkin;

    @Column(name = "check_out_time")
    public LocalDateTime checkout;

    @Column(name = "issue_fixed")
    public String issueFixed;

    @Column(name = "assigned_to")
    public String assignedTo;

    @Column(name = "service_id")
    public int serviceId;
}