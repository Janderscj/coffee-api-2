package com.josh.coffeeapi2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Entity
public class MenuItem {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank
    private String name;

    
    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotBlank
    private String category;

    private boolean isSpecial = false;

    private boolean isAvailable = true;

    public MenuItem(){}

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

    public boolean getIsSpecial() {
        return isSpecial;
    }

    public boolean getIsAvailable() {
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

    public void setIsSpecial(boolean special) {
        isSpecial = special;
    }

    public void setIsAvailable(boolean available) {
        isAvailable = available;
    }
}