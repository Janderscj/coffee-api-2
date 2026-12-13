package com.josh.coffeeapi2.exception;


public class MenuItemNotFoundException extends RuntimeException {

    public MenuItemNotFoundException(Long id) {
        super("Menu item " + id +" not found");
    }
}
