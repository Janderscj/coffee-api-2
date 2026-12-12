package com.josh.coffeeapi2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class MenuItem {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private String category;

    private Boolean isSpecial;

    private Boolean isAvailable;

    public MenuItem(){}


    public MenuItem(Long id, String name, String description, BigDecimal price, String category, Boolean isAvailable, Boolean isSpecial){
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.isAvailable = isAvailable;
        this.isSpecial = isSpecial;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public Boolean getIsSpecial() {
        return isSpecial;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription( String description) {
        this.description = description;
    }

    public void setPrice( BigDecimal price){
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setIsSpecial(Boolean special) {
        isSpecial = special;
    }

    public void setIsAvailable(Boolean available) {
        isAvailable = available;
    }
}