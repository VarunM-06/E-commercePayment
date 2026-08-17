package com.EcommercePayment.System.Services;

import com.EcommercePayment.System.Models.Product;
import com.EcommercePayment.System.Repository.Repository;
import com.EcommercePayment.System.dto.ProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

    @Autowired
    private Repository repository;

    public void addit(Product product) {
        repository.save(product);
    }



    public ProductDto getProduct(String name) {

        Product product=repository.findByName(name).orElseThrow(()->new RuntimeException() );

        return ProductDto.builder()
                .name(product.getName())
                .price(product.getPrice())
                .build();
    }

    public ProductDto contains(String name) {

        List<Product> products =repository.findByNameContainingIgnoreCase(name);

        return (ProductDto) products.stream()
                .map(product -> ProductDto.builder()
                        .name(product.getName())
                        .price(product.getPrice())
                        .build())
                .toList();

    }
}
