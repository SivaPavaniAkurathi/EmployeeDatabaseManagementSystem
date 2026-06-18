package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/addToCart/{id}")
    public String addToCart(@PathVariable Long id) {

        Product p = productRepository.findById(id).orElse(null);

        if (p != null) {

            Cart cart = new Cart();

            cart.setProductName(p.getName());
            cart.setPrice(p.getPrice());

            cartService.save(cart);
        }

        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String cart(Model model) {

        model.addAttribute("items", cartService.getAll());

        return "cart";
    }

    @GetMapping("/deleteCart/{id}")
    public String delete(@PathVariable Long id) {

        cartService.delete(id);

        return "redirect:/cart";
    }
}