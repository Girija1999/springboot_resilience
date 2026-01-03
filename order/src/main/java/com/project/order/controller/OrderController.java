package com.project.order.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    
    OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }


    @GetMapping("/order")
    public String orderProductInCart(){
        List<String> products = orderService.orderProductFromCart();
        StringBuilder sb = new StringBuilder();
        for(String product: products) {
            sb.append(product).append(", ");
        }
        return sb.toString() + " ordered successfully";
    }
}
