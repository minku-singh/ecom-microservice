package com.minku.spring_boot_app1.service;

import com.minku.spring_boot_app1.ResourceNotFoundException;
import com.minku.spring_boot_app1.model.Product;
import com.minku.spring_boot_app1.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public String addProduct(Product product) {
        productRepository.save(product);
        return "Saved!";
    }

    public Product getProductById(Integer id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found!"));
    }
}
