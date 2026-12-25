package com.example.pract.Controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

import com.example.pract.Interfaces.ProductService;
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
    private final ProductService productService;
    private static final Logger log = LoggerFactory.getLogger(AddProduct.class);

    public AddProduct(FruitRepository fruitRepository, VegetableRepository vegetableRepository, ProductService productService) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
        this.productService = productService;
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

        boolean hasErrors = "fruit".equals(productSelect) ? fruitResult.hasErrors() :
                            "vegetable".equals(productSelect) ? vegetableResult.hasErrors() :
                            true;

        if (hasErrors) {
            log.error("Ошибка данных, неверный ввод product:{}", productSelect);
            ra.addFlashAttribute("error", "Проверьте правильность заполнения полей");
            return "redirect:/main";
        }

        try {
            productService.AddProduct(productSelect, fruit, vegetable);
            String msg = "fruit".equals(productSelect) ? "Фрукт успешно добавлен" : "Овощ успешно добавлен";
            ra.addFlashAttribute("msg", msg);
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e);
        }

        return "redirect:/main";
    }
}
    

  