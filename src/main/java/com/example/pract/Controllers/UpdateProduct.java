package com.example.pract.Controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.pract.Interfaces.ProductService;
import com.example.pract.Repositories.FruitRepository;
import com.example.pract.Repositories.VegetableRepository;

import jakarta.validation.constraints.*;


@Controller 
@RequestMapping ("/update")
public class UpdateProduct {

    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;
    private final ProductService productService;
    private static final Logger log = LoggerFactory.getLogger(UpdateProduct.class);

    public UpdateProduct(FruitRepository fruitRepository, VegetableRepository vegetableRepository, ProductService productService) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
        this.productService = productService;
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
    public String updateProduct(@RequestParam @Min(1) Long id, @RequestParam @Min(1) @Max(200) Integer count, @RequestParam String productSelect, RedirectAttributes ra) {
        try {
            productService.updateProduct(id, count, productSelect);
            String msg = "fruit".equals(productSelect) ? "Фрукт успешно изменен" : "Овощ успешно изменен";
            ra.addFlashAttribute("msg", msg);
        } catch (IllegalArgumentException e) {
            log.error("Ошибка данных");
            ra.addFlashAttribute("error", e);
        }
        
        return "redirect:/update";
    }
    
}
