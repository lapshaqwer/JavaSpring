package com.example.pract;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
/*import org.springframework.web.bind.annotation.ResponseBody;*/
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.validation.BindingResult;

import com.example.pract.Product.Fruit;
import com.example.pract.Product.Vegetable;
import com.example.pract.Repositories.FruitRepository;
import com.example.pract.Repositories.VegetableRepository;

import jakarta.validation.Valid;

/*import com.example.pract.Exeption.ProductAlreadyExistsException;*/

@Controller 
@RequestMapping ("/main")
public class AddProduct {

    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;

    public AddProduct(FruitRepository fruitRepository, VegetableRepository vegetableRepository) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
    }

    //Добавление продуктов в модель
    @ModelAttribute ("vegetables")
    public void addVegetable (Model model) {
        model.addAttribute("vegetables", vegetableRepository.findAll());
    }

    @ModelAttribute ("fruits")
    public void addFruit(Model model) {
        model.addAttribute("fruits", fruitRepository.findAll());
    }

    
    @GetMapping
    public String ShowDesignForm() {
        return "main";
    }

    @PostMapping ("/add")
    public String addBtn(@Valid @ModelAttribute Fruit fruit, BindingResult fruitResult,
                    @Valid @ModelAttribute Vegetable vegetable, BindingResult vegetableResult,
                    @RequestParam String productSelect,
                    RedirectAttributes ra) {  

        fruitResult.getFieldErrors().forEach(e ->
        System.out.println("FRUIT field=" + e.getField()
        + " code=" + e.getCode()
        + " rejected=" + e.getRejectedValue()
        + " msg=" + e.getDefaultMessage()));

        vegetableResult.getFieldErrors().forEach(e ->
        System.out.println("VEG field=" + e.getField()
        + " code=" + e.getCode()
        + " rejected=" + e.getRejectedValue()
        + " msg=" + e.getDefaultMessage()));

        boolean hasErrors = "fruit".equals(productSelect) ? fruitResult.hasErrors() :
                            "vegetable".equals(productSelect) ? vegetableResult.hasErrors() :
                            true;

        if (hasErrors) {
            ra.addFlashAttribute("error", "Проверьте правильность заполнения полей");
            return "redirect:/main";
        }

        if ("fruit".equals(productSelect)) {
            fruitRepository.save(fruit);
            ra.addFlashAttribute("msg", "Фрукт успешно добавлен");
        } else if ("vegetable".equals(productSelect)) {
            vegetableRepository.save(vegetable);
            ra.addFlashAttribute("msg", "Овощ успешно добавлен");
        } else {
            ra.addFlashAttribute("error", "Не удалось добавить продукт");
        }

        return "redirect:/main";
        }
    }

    

  