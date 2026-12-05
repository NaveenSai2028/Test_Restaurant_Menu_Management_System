package com.example.demo.service;

import com.example.demo.Model.MenuItem;
import java.util.List;

public interface MenuItemService {
    MenuItem addMenuItem(MenuItem item);
    List<MenuItem> getAllMenuItems();
    MenuItem getMenuItemById(Long id);
    MenuItem updateMenuItem(Long id, MenuItem item);
    void deleteMenuItem(Long id);
}
