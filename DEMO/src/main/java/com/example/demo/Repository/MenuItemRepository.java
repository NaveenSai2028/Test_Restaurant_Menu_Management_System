package com.example.demo.Repository;

import com.example.demo.Model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    Optional<MenuItem> findByItemNameIgnoreCaseAndCategoryIgnoreCase(String itemName, String category);
}
