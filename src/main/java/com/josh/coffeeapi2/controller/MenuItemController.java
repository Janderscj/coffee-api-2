package com.josh.coffeeapi2.controller;

import com.josh.coffeeapi2.model.MenuItem;
import com.josh.coffeeapi2.service.MenuItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    // GET ALL ITEMS
    @GetMapping("/menu")
    public List<MenuItem> getAllMenuItems() {
        return menuItemService.getAllMenuItems() ;
    }

    // POST
    @PostMapping("/menu")
    public ResponseEntity<MenuItem> createMenuItem(
            @RequestBody MenuItem menuItem) {
        MenuItem newMenuItem = menuItemService.createMenuItem(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(newMenuItem);
    }

    // GET MENU ITEM BY ID
    @GetMapping("/menu/{id}")
    public ResponseEntity<MenuItem> findMenuItemById(@PathVariable Long id) {
        MenuItem menuItem = menuItemService.getMenuItem(id);
        return ResponseEntity.ok(menuItem);
    }
}
