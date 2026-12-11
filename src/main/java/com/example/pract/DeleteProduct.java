package com.example.pract;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.pract.Repositories.FruitRepository;
import com.example.pract.Repositories.VegetableRepository;



@Controller 
@RequestMapping ("/delete")
public class DeleteProduct {

    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;

    public DeleteProduct(FruitRepository fruitRepository, VegetableRepository vegetableRepository) {
        this.fruitRepository = fruitRepository;
        this.vegetableRepository = vegetableRepository;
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
        if ("fruit".equals(productSelect)) {
            if (fruitRepository.existsById(id)) {
                fruitRepository.deleteById(id);  
                ra.addFlashAttribute("msg", "Фрукт успешно удален");
            } else {
                ra.addFlashAttribute("error", "Фрукт с id " + id + " не найден");
            }
        } else if ("vegetable".equals(productSelect)) {
            if (vegetableRepository.existsById(id)) {
                vegetableRepository.deleteById(id);
                ra.addFlashAttribute("msg", "Овощ успешно удален");
            } else {
                ra.addFlashAttribute("msg", "Овощ с id " + id + " не найден");
            }
        } else {
            ra.addFlashAttribute("error", "Неизвестная ошибка");
        }

        return "redirect:/delete";
        }
}
