package com.example.pract;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
/*import org.springframework.web.bind.annotation.ResponseBody;*/
import org.springframework.web.bind.annotation.RequestParam;

import com.example.pract.Product.Fruit;
import com.example.pract.Product.Vegetable;
import com.example.pract.Repositories.FruitRepository;
import com.example.pract.Repositories.VegetableRepository;

/*import com.example.pract.Exeption.ProductAlreadyExistsException;*/

@Controller 
@RequestMapping ("/main")
public class Output {

    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;

    public Output(FruitRepository fruitRepository, VegetableRepository vegetableRepository) {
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
    public String addBtn(@ModelAttribute Fruit fruit,
                    @ModelAttribute Vegetable vegetable,
                    @RequestParam String productSelect) {
        if ("fruit".equals(productSelect)) {
            fruitRepository.save(fruit);
        } else if ("vegetable".equals(productSelect)) {
            vegetableRepository.save(vegetable);
        }

        return "redirect:/main";
        }

    @PostMapping ("/delete")
     public String delBtn(@RequestParam Long id,
                    @RequestParam String productSelect) {
        if ("fruit".equals(productSelect)) {
            fruitRepository.deleteById(id);
        } else if ("vegetable".equals(productSelect)) {
            vegetableRepository.deleteById(id);
        }

        return "redirect:/main";
        }
    }

    

  