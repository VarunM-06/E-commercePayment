package com.EcommercePayment.System.controller;


import com.EcommercePayment.System.Models.Product;
import com.EcommercePayment.System.Services.ProductService;
import com.EcommercePayment.System.dto.ProductDto;
import org.hibernate.annotations.Audited;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping
@RestController
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public void createProduct(@RequestBody Product product){
        service.addit(product);
    }

    @GetMapping
    public ProductDto getProduct(@RequestBody String name){
        return service.getProduct(name);
    }

}
