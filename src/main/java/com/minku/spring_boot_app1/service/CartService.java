package com.minku.spring_boot_app1.service;

import com.minku.spring_boot_app1.model.Cart;
import com.minku.spring_boot_app1.repo.CartRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    @Autowired
    CartRepo cartRepo;

    public List<Cart> getCart() {
        return cartRepo.findAll();
    }


    public String addToCart(Cart cart) {
        cartRepo.save(cart);
        return "saved!";
    }
}
