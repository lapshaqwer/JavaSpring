package com.example.pract.Interfaces;

import com.example.pract.Product.Fruit;
import com.example.pract.Product.Vegetable;

public interface ProductService {
    void deleteProduct(Long id, String productType);
    void AddProduct(String productType, Fruit fruit, Vegetable vegetable);
    void updateProduct(Long id, Integer count, String productType);
}
