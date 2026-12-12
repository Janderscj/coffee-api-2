package com.josh.coffeeapi2.service;

import com.josh.coffeeapi2.exception.MenuItemNotFoundException;
import com.josh.coffeeapi2.model.MenuItem;
import com.josh.coffeeapi2.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository){
        this.menuItemRepository = menuItemRepository;
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public MenuItem getMenuItem (Long id) {
        return menuItemRepository
                .findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException(id));
    }

    public MenuItem createMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> getByCategory(String category) {
        return menuItemRepository.findByCategory(category);
    }

    public MenuItem updateMenuItem( Long id, MenuItem updatedMenuItem){
        MenuItem existingItem = getMenuItem(id);

        existingItem.setName(updatedMenuItem.getName());
        existingItem.setPrice(updatedMenuItem.getPrice());
        existingItem.setDescription(updatedMenuItem.getDescription());
        existingItem.setCategory(updatedMenuItem.getCategory());
        existingItem.setIsAvailable(updatedMenuItem.getIsAvailable());
        existingItem.setIsSpecial(updatedMenuItem.getIsSpecial());

        return menuItemRepository.save(existingItem);
    }

    public void deleteMenuItem(Long id){
        MenuItem existingItem = getMenuItem(id);
        menuItemRepository.delete(existingItem);
    }

}
