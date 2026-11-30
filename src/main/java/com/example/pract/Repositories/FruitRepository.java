package com.example.pract.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pract.Product.Fruit;


public interface FruitRepository extends JpaRepository<Fruit, Long> {
    
}