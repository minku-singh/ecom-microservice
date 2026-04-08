package com.minku.spring_boot_app1.controller;

import com.minku.spring_boot_app1.model.Cart;
import com.minku.spring_boot_app1.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cart")
public class CartController {

    @Autowired
    CartService cartService;

    @GetMapping
    public List<Cart> getCart(){
        return cartService.getCart();
    }

    @PostMapping
    public String addToCart(@RequestBody Cart cart){
        return cartService.addToCart(cart);
    }
}
