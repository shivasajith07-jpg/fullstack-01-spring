package com.unnathy.learning_fullstack.customer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MachineRepo extends JpaRepository<Machine, Integer> {
}