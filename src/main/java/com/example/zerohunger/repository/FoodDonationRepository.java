package com.example.zerohunger.repository;

import com.example.zerohunger.model.FoodDonation;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FoodDonationRepository extends MongoRepository<FoodDonation, String> {
    // You can add custom query methods here if needed
    // For example: List<FoodDonation> findByFoodType(String foodType);
}