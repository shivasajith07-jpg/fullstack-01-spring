package com.unnathy.learning_fullstack;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "menu_items", schema = "fullstack")
@Data
public class MenuItem {
    @Id
    private int id;
    private String name;
    private BigDecimal price;

    @Column(name = "original_price")
    private BigDecimal originalPrice;

    @Column(name = "is_vegetarian")
    private boolean isVegetarian;

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(name = "restaurant_id")
    private int restaurantId;

    // getters and setters for each field
}