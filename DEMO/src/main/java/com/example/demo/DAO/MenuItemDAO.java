package com.example.demo.DAO;

import com.example.demo.Model.MenuItem;
import com.example.demo.Repository.MenuItemRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class MenuItemDAO {

    private final MenuItemRepository repository;

    public MenuItemDAO(MenuItemRepository repository) {
        this.repository = repository;
    }

    public MenuItem save(MenuItem item) {
        return repository.save(item);
    }

    public List<MenuItem> findAll() {
        return repository.findAll();
    }

    public Optional<MenuItem> findById(Long id) {
        return repository.findById(id);
    }

    public Optional<MenuItem> findDuplicateItem(String itemName, String category) {
        return repository.findByItemNameIgnoreCaseAndCategoryIgnoreCase(itemName, category);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
