package com.example.zerohunger.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "donations")
public class FoodDonation {

    @Id
    private String id;
    private String donorName;
    private String foodType;
    private int quantity;

    // Constructors, Getters, and Setters
    public FoodDonation() {}

    public FoodDonation(String donorName, String foodType, int quantity) {
        this.donorName = donorName;
        this.foodType = foodType;
        this.quantity = quantity;
    }

    // Getters and Setters for all fields...
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}