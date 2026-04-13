package org.example.session7_ex2.controller;

import org.example.session7_ex2.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays; import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {
    @ModelAttribute("categories")
    public List<String> populateCategories() { return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping"); }

    @GetMapping("/add")
    public String showAdd(Model model) { model.addAttribute("dish", new Dish()); return "dish-add"; }

    @PostMapping("/add")
    public String processAdd(@ModelAttribute("dish") Dish dish) { return "redirect:/merchant/dish/search"; }

    @GetMapping("/edit")
    public String showEdit(Model model) { model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống")); return "dish-edit"; }

    @GetMapping("/search")
    public String showSearch(@RequestParam(name="keyword", required=false) String keyword,
                             @RequestParam(name="filterCategory", required=false) String filterCategory, Model model) {
        model.addAttribute("keyword", keyword); model.addAttribute("filterCategory", filterCategory); return "dish-search";
    }
}