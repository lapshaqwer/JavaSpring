package com.example.pract.Services;

import org.springframework.stereotype.Service;

import com.example.pract.Interfaces.ProductService;
import com.example.pract.Product.Fruit;
import com.example.pract.Product.Vegetable;
import com.example.pract.Repositories.FruitRepository;
import com.example.pract.Repositories.VegetableRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductServiceImpl implements ProductService{
    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;

    public ProductServiceImpl(FruitRepository fruitRepository, VegetableRepository vegetableRepository) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
    }

    @Override
    public void deleteProduct(Long id, String productType) {
        if ("fruit".equals(productType)) {
            if (fruitRepository.existsById(id)) {
                fruitRepository.deleteById(id);
            } else {
                throw new IllegalArgumentException("Фрукт с id " + id + " отсутствует");   
            }
        } else if ("vegetable".equals(productType)) {
            if (!vegetableRepository.existsById(id)) {
                vegetableRepository.deleteById(id);
            } else {
                throw new IllegalArgumentException("Овощ с id " + id + " отсутствует");
            }
        } else {
            throw new IllegalArgumentException("Неизвестный тип продукта: " + productType);
        }
    }

    @Override
    @Transactional
    public void AddProduct(String productType, Fruit fruit, Vegetable vegetable) {
        if ("fruit".equals(productType)) {
            fruitRepository.save(fruit);
        } else if ("vegetable".equals(productType)) {
            vegetableRepository.save(vegetable);
        } else {
            throw new IllegalArgumentException("Неизвестный тип продукта");
        }
    }

    @Override
    @Transactional
    public void updateProduct(Long id, Integer count, String productType) {
        if ("fruit".equals(productType)) {
            Fruit fruit = fruitRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Фрукт с id " + id + " не найден"));
            fruit.setCount(count);
            fruitRepository.save(fruit);
        } else if ("vegetable".equals(productType)) {
            Vegetable vegetable = vegetableRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Овощ с id " + id + " не найден"));
            vegetable.setCount(count);
            vegetableRepository.save(vegetable);
        } else {
            throw new IllegalArgumentException("Проверьте правильность данных");
        }
    }
}
