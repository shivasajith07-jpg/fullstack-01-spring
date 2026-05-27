package com.unnathy.learning_fullstack.customer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceTicketRepo extends JpaRepository<ServiceTicket, Integer> {
}
