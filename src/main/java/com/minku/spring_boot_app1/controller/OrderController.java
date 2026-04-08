package com.minku.spring_boot_app1.controller;

import com.minku.spring_boot_app1.model.Orders;
import com.minku.spring_boot_app1.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping
    public List<Orders> getOrders(){
        return orderService.getOrders();
    }

    @PostMapping
    public String addOrder(@RequestBody Orders order){
        return orderService.addOrder(order);
    }
}
