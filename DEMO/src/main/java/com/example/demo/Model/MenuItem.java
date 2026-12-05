package com.example.demo.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "menu_items")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "menu_item_id")
    private Long menuItemId;

    @Column(name = "item_name", nullable = false, length = 100)
    private String itemName;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(name = "cuisine_type", nullable = false, length = 50)
    private String cuisineType;

    @Column(length = 255)
    private String description;

    @Column(nullable = false)
    private Double price;

    @Column(name = "preparation_time", nullable = false)
    private Integer preparationTime;

    @Column(name = "is_vegetarian", nullable = false)
    private Boolean isVegetarian;

    @Column(name = "availability_status", nullable = false)
    private Boolean availabilityStatus;

    public MenuItem() {
    }

    public MenuItem(Long menuItemId, String itemName, String category, String cuisineType,
                    String description, Double price, Integer preparationTime,
                    Boolean isVegetarian, Boolean availabilityStatus) {
        this.menuItemId = menuItemId;
        this.itemName = itemName;
        this.category = category;
        this.cuisineType = cuisineType;
        this.description = description;
        this.price = price;
        this.preparationTime = preparationTime;
        this.isVegetarian = isVegetarian;
        this.availabilityStatus = availabilityStatus;
    }

    public Long getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(Long menuItemId) {
        this.menuItemId = menuItemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getPreparationTime() {
        return preparationTime;
    }

    public void setPreparationTime(Integer preparationTime) {
        this.preparationTime = preparationTime;
    }

    public Boolean getIsVegetarian() {
        return isVegetarian;
    }

    public void setIsVegetarian(Boolean isVegetarian) {
        this.isVegetarian = isVegetarian;
    }

    public Boolean getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(Boolean availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}
