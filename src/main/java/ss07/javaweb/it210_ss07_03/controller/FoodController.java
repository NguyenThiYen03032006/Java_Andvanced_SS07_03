package ss07.javaweb.it210_ss07_03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import ss07.javaweb.it210_ss07_03.model.Food;
import ss07.javaweb.it210_ss07_03.service.FoodService;

@Controller
@RequestMapping("/food")
public class FoodController {
    @Autowired
    private FoodService foodService;

    // Hiển thị form thêm món ăn
    @GetMapping("/add")
    public String showForm(Model model){
        model.addAttribute("food", new Food());
        return "add-food";
    }

    @PostMapping("/add")
    public String addFood(@RequestParam("name") String name,
                          @RequestParam("category") String category,
                          @RequestParam("price") double price,
                          @RequestParam("img") MultipartFile file,
                          Model model){
        String result = foodService.addFood(name, price, category, file);
        if(!result.equals("Hoan thanh")){
            model.addAttribute("error", result);
            model.addAttribute("food", new Food());
            return "add-food";
        }

        model.addAttribute("success", "Thêm món thành công");
        model.addAttribute("food", new Food());
        return "add-food";
    }
}