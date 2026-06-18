package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController
{

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public String viewProducts(Model model) {

        model.addAttribute("products",
                service.getAllProducts());

        return "products";
    }
}
