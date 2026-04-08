package com.minku.spring_boot_app1.service;

import com.minku.spring_boot_app1.model.Orders;
import com.minku.spring_boot_app1.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepo orderRepo;

    public List<Orders> getOrders() {
        return orderRepo.findAll();
    }

    public String addOrder(Orders order) {
        orderRepo.save(order);
        return "saved!";
    }
}
