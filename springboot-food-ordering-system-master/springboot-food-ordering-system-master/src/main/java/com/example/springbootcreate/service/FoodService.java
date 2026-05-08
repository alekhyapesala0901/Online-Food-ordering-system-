package com.example.springbootcreate.service;

import com.example.springbootcreate.entity.Food;
import com.example.springbootcreate.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    // Add food
    public Food addFood(Food food){
        return foodRepository.save(food);
    }

    // Get all foods
    public List<Food> getFoods(){
        return foodRepository.findAll();
    }
    // Update food
    public Food update(Long id, Food food){
        Food existing = foodRepository.findById(id).orElseThrow();
        existing.setFoodName(food.getFoodName());
        existing.setPrice(food.getPrice());
        existing.setCategory(food.getCategory());
        return foodRepository.save(existing);
    }

    // Delete food
    public void delete(Long id){
        foodRepository.deleteById(id);
    }
}