package com.example.pract.Services;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    public ProductServiceImpl(FruitRepository fruitRepository, VegetableRepository vegetableRepository) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
    }

    @Override
    @Transactional
    public void deleteProduct(Long id, String productType) {
        log.info("Начало удаления продукта: type:{}, id:{}", productType, id);
        if ("fruit".equals(productType)) {
            if (fruitRepository.existsById(id)) {
                fruitRepository.deleteById(id);
                log.info("Фрукт успешно удален id:{}, type:{}", id, productType);
            } else {
                log.error("Ошибка удаления продукта, фрукт с id:{} отсутствует", id);
                throw new IllegalArgumentException("Фрукт с id " + id + " отсутствует");   
            }
        } else if ("vegetable".equals(productType)) {
            if (vegetableRepository.existsById(id)) {
                log.info("Овощ успешно удален id:{}, type:{}", id, productType);
                vegetableRepository.deleteById(id);
            } else {
                log.error("Ошибка удаления продукта, овощ с id:{} отсутствует", id);
                throw new IllegalArgumentException("Овощ с id " + id + " отсутствует");
            }
        } else {
            log.error("Ошибка удаления продукта, неизвестный тип");
            throw new IllegalArgumentException("Неизвестный тип продукта: " + productType);
        }
    }

    @Override
    @Transactional
    public void AddProduct(String productType, Fruit fruit, Vegetable vegetable) {
        log.info("Начало добавления продукта type:{}", productType);
        if ("fruit".equals(productType)) {
            fruitRepository.save(fruit);
            log.info("Фрукт добавлен id:{}", fruit.getId());
        } else if ("vegetable".equals(productType)) {
            vegetableRepository.save(vegetable);
            log.info("Овощ добавлен id:{}", vegetable.getId());
        } else {
            log.error("Не удалось добавить продукт, неизвестный тип");
            throw new IllegalArgumentException("Неизвестный тип продукта");
        }
    }

    @Override
    @Transactional
    public void updateProduct(Long id, Integer count, String productType) {
        log.info("Начало обновления продукта id:{}, count:{}, type:{}", id, count, productType);
        if ("fruit".equals(productType)) {
            Fruit fruit = fruitRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Фрукт с id " + id + " не найден"));
            fruit.setCount(count);
            log.info("Фрукт успешно изменен id:{}, count:{}, type:{}", id, count, productType);
            fruitRepository.save(fruit);
        } else if ("vegetable".equals(productType)) {
            Vegetable vegetable = vegetableRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Овощ с id " + id + " не найден"));
            vegetable.setCount(count);
            log.info("Овощ успешно изменен id:{}, count:{}, type:{}", id, count, productType);
            vegetableRepository.save(vegetable);
        } else {
            log.error("Ошибка данных, id:{}, count:{}, type:{}", id, count, productType);
            throw new IllegalArgumentException("Проверьте правильность данных");
        }
    }
}
