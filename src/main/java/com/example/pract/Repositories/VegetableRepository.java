package com.example.pract.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pract.Product.Vegetable;

public interface VegetableRepository extends JpaRepository<Vegetable, Long> {
    
}
