package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Product;
import com.example.demo.serviceimpl.ProductServiceImpl;

@Controller
public class ProductController {

    @Autowired
    ProductServiceImpl service;

    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", service.getAllProducts());
        return "products";
    }

    @PostMapping("/AddProduct")
    public String addProduct(Product product) {
        service.addProduct(product);
        return "redirect:/products";
    }
    @GetMapping("/AddProduct")
    public String addproductpage() {
    	return "AddProduct";
    }
    
}