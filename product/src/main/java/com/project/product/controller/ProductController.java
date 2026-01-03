package com.project.product.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    
    List<String> products = List.of("Apple iphone 17 pro max", "Oneplus 15");

    @GetMapping("/products")
    public List<String> getProductInCart(){
        // try {
        //     Thread.sleep(3000);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        //     e.printStackTrace();
        // }
        return products;
    }
}
