package com.example.springbootcreate.controller;

import com.example.springbootcreate.entity.Food;
import com.example.springbootcreate.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foods")
public class FoodController {

    @Autowired
    private FoodService foodService;

    // Add food
    @PostMapping("/add")
    public Food addFood(@RequestBody Food food){
        return foodService.addFood(food);
    }

    // Get all foods
    @GetMapping
    public List<Food> getFoods(){
        return foodService.getFoods();
    }

    // Update food
    @PutMapping("/{id}")
    public Food update(@PathVariable Long id, @RequestBody Food food){
        return foodService.update(id, food);
    }

    // Delete food
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        foodService.delete(id);
    }
}