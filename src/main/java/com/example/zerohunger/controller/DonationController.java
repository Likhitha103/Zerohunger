package com.example.zerohunger.controller;

import com.example.zerohunger.model.FoodDonation;
import com.example.zerohunger.repository.FoodDonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
public class DonationController {

    @Autowired
    private FoodDonationRepository repository;

    @GetMapping
    public List<FoodDonation> getAllDonations() {
        return repository.findAll();
    }

    @PostMapping
    public FoodDonation addDonation(@RequestBody FoodDonation donation) {
        return repository.save(donation);
    }
}