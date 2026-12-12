package com.josh.coffeeapi2.controller;

import com.josh.coffeeapi2.model.MenuItem;
import com.josh.coffeeapi2.repository.MenuItemRepository;
import com.josh.coffeeapi2.service.MenuItemService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/menu")
public class MenuItemController {

    private final MenuItemRepository menuItemRepository;
    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService, MenuItemRepository menuItemRepository) {
        this.menuItemService = menuItemService;
        this.menuItemRepository = menuItemRepository;
    }

    // GET ALL ITEMS
    @GetMapping("/")
    public List<MenuItem> getAllMenuItems() {
        return menuItemService.getAllMenuItems() ;
    }

    // GET MENU ITEM BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> findMenuItemById(@PathVariable Long id) {
        MenuItem menuItem = menuItemService.getMenuItem(id);
        return ResponseEntity.ok(menuItem);
    }

    // POST Create Menu Item
    @PostMapping("/")
    public ResponseEntity<MenuItem> createMenuItem(
            @RequestBody @Valid MenuItem menuItem) {
        MenuItem newMenuItem = menuItemService.createMenuItem(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(newMenuItem);
    }

    // PUT Update Menu Item
    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(
            @PathVariable Long id,
            @RequestBody @Valid MenuItem menuItem) {
        MenuItem updatedMenuItem = menuItemService.updateMenuItem(id, menuItem);
        return ResponseEntity.ok(updatedMenuItem);
    }

    // DELETE MENU ITEM
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    } 
}
