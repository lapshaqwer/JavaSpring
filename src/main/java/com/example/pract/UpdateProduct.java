package com.example.pract;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.pract.Product.Fruit;
import com.example.pract.Product.Vegetable;
import com.example.pract.Repositories.FruitRepository;
import com.example.pract.Repositories.VegetableRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.constraints.*;


@Controller 
@RequestMapping ("/update")
public class UpdateProduct {

    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;

    public UpdateProduct(FruitRepository fruitRepository, VegetableRepository vegetableRepository) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
    }

    @ModelAttribute ("fruits")
    public void addFruit(Model model) {
        model.addAttribute("fruits", fruitRepository.findAll());
    }

    @ModelAttribute ("vegetables")
    public void addVegetable(Model model) {
        model.addAttribute("vegetables", vegetableRepository.findAll());
    }

    @GetMapping 
    public String showUpdateForm() {
        return "update";
    }

    @PatchMapping ("/updateProductForm")
    @Transactional 
    public String updateProduct(@RequestParam @Min(1) Long id, @RequestParam @Min(1) @Max(200) Integer count, @RequestParam String productSelect, RedirectAttributes ra) {
        if ("fruit".equals(productSelect) && fruitRepository.existsById(id)) {
            if (fruitRepository.existsById(id)) {
                Fruit fruit = fruitRepository.findById(id).orElseThrow();
                fruit.setCount(count);
                ra.addFlashAttribute("msg", "Фрукт успешно добавлен");
            } else {
                ra.addFlashAttribute("error", "Фрукт с id " + id + " не найден");
            }  
        } 

        else if ("vegetable".equals(productSelect)) {
            if (vegetableRepository.existsById(id)) {
                Vegetable vegetable = vegetableRepository.findById(id).orElseThrow();
                vegetable.setCount(count);
                ra.addFlashAttribute("msg", "Овощ успешно добавлен");
            } else {
                ra.addFlashAttribute("error", "Овощ с id " + id + " не найден");
            }
        } 
        
        else {
            ra.addFlashAttribute("error", "Неизвестная ошибка");
        }
        
        return "redirect:/update";
    }
    
}
