package com.example.springbootcreate.repository;

import com.example.springbootcreate.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food, Long> {
}