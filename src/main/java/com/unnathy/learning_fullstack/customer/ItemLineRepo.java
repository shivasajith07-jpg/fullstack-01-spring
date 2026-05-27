package com.unnathy.learning_fullstack.customer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemLineRepo extends JpaRepository<ItemLine, Integer>{
}