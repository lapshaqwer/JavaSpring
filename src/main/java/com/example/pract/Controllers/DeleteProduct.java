package com.example.pract.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.pract.Interfaces.ProductService;
import com.example.pract.Repositories.FruitRepository;
import com.example.pract.Repositories.VegetableRepository;



@Controller 
@RequestMapping ("/delete")
public class DeleteProduct {

    private final ProductService productService;
    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;

    public DeleteProduct(FruitRepository fruitRepository, VegetableRepository vegetableRepository, ProductService productService) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
        this.productService = productService;
    }

    @GetMapping 
    public String showDeleteForm() {
        return "delete";
    }

    @ModelAttribute ("fruits")
    public void addFruit (Model model) {
        model.addAttribute("fruits", fruitRepository.findAll());
    }

    @ModelAttribute ("vegetables")
    public void addVegetable (Model model) {
        model.addAttribute("vegetables", vegetableRepository.findAll());
    }

    @PostMapping ("/deleteProductForm")
     public String delBtn(@RequestParam Long id,
                    @RequestParam String productSelect,
                    RedirectAttributes ra) {
        try {
            productService.deleteProduct(id, productSelect);
            String msg = "fruit".equals(productSelect) ? "Фрукт успешно удален" : "Овощ успешно удален";
            ra.addFlashAttribute("msg", msg);
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e);
        }

        return "redirect:/delete";
        }
}
