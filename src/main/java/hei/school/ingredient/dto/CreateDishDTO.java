package hei.school.ingredient.dto;

import hei.school.ingredient.entity.DishTypeEnum;

public class CreateDishDTO {
    private String name;
    private DishTypeEnum category; // Correspond à dish_type en DB (entrée, résistance, dessert)
    private Double sellingPrice;

    // Getters et Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public DishTypeEnum getCategory() { return category; }
    public void setCategory(DishTypeEnum category) { this.category = category; }
    public Double getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(Double sellingPrice) { this.sellingPrice = sellingPrice; }
}

