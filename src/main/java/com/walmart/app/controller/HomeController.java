package com.walmart.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "<h1>🛒 Welcome to Walmart Online Store</h1>" +
               "<p>Find amazing products at everyday low prices.</p>";
    }

    @GetMapping("/products")
    public String products() {
        return "<h2>📦 Products</h2>" +
               "<ul>" +
               "<li>Laptop - $999</li>" +
               "<li>Smartphone - $699</li>" +
               "<li>Headphones - $199</li>" +
               "</ul>";
    }
}
