package com.unnathy.learning_fullstack;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {

    List <MenuItem> findByname (String name);
}
;