package com.example.demo.service;

import com.example.demo.DAO.MenuItemDAO;
import com.example.demo.Model.MenuItem;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemDAO dao;

    public MenuItemServiceImpl(MenuItemDAO dao) {
        this.dao = dao;
    }

    private void validateMenuItem(MenuItem item) {
        if (item.getItemName() == null || item.getItemName().trim().isEmpty()) {
            throw new IllegalArgumentException("Item Name cannot be empty.");
        }
        if (item.getCategory() == null || item.getCategory().trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        if (item.getCuisineType() == null || item.getCuisineType().trim().isEmpty()) {
            throw new IllegalArgumentException("Cuisine Type cannot be empty.");
        }
        if (item.getPrice() == null || item.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
        if (item.getPreparationTime() == null || item.getPreparationTime() <= 0) {
            throw new IllegalArgumentException("Preparation Time must be greater than 0 minutes.");
        }
    }

    @Override
    public MenuItem addMenuItem(MenuItem item) {
        validateMenuItem(item);
        item.setMenuItemId(null); // Ensure auto-increment on POST

        Optional<MenuItem> duplicate = dao.findDuplicateItem(
                item.getItemName().trim(), item.getCategory().trim());
        if (duplicate.isPresent()) {
            throw new IllegalArgumentException("Duplicate Menu Item: '" + item.getItemName().trim()
                    + "' already exists in category '" + item.getCategory().trim() + "'.");
        }

        item.setItemName(item.getItemName().trim());
        item.setCategory(item.getCategory().trim());
        item.setCuisineType(item.getCuisineType().trim());
        if (item.getDescription() != null) {
            item.setDescription(item.getDescription().trim());
        }
        if (item.getIsVegetarian() == null) {
            item.setIsVegetarian(true);
        }
        if (item.getAvailabilityStatus() == null) {
            item.setAvailabilityStatus(true);
        }
        return dao.save(item);
    }

    @Override
    public List<MenuItem> getAllMenuItems() {
        return dao.findAll();
    }

    @Override
    public MenuItem getMenuItemById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid Menu Item ID: " + id);
        }
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Menu Item not found with ID: " + id));
    }

    @Override
    public MenuItem updateMenuItem(Long id, MenuItem updated) {
        validateMenuItem(updated);
        MenuItem existing = getMenuItemById(id);

        Optional<MenuItem> duplicate = dao.findDuplicateItem(
                updated.getItemName().trim(), updated.getCategory().trim());
        if (duplicate.isPresent() && !duplicate.get().getMenuItemId().equals(id)) {
            throw new IllegalArgumentException("Duplicate Menu Item: '" + updated.getItemName().trim()
                    + "' already exists in category '" + updated.getCategory().trim() + "'.");
        }

        existing.setItemName(updated.getItemName().trim());
        existing.setCategory(updated.getCategory().trim());
        existing.setCuisineType(updated.getCuisineType().trim());
        existing.setDescription(updated.getDescription() != null ? updated.getDescription().trim() : null);
        existing.setPrice(updated.getPrice());
        existing.setPreparationTime(updated.getPreparationTime());
        existing.setIsVegetarian(updated.getIsVegetarian() != null ? updated.getIsVegetarian() : existing.getIsVegetarian());
        existing.setAvailabilityStatus(updated.getAvailabilityStatus() != null
                ? updated.getAvailabilityStatus() : existing.getAvailabilityStatus());

        return dao.save(existing);
    }

    @Override
    public void deleteMenuItem(Long id) {
        getMenuItemById(id);
        dao.deleteById(id);
    }
}
