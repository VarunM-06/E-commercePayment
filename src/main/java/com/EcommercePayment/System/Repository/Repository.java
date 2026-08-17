package com.EcommercePayment.System.Repository;


import com.EcommercePayment.System.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Product,Long>{


    Optional<Product> findByName(String name);
    List<Product> findByNameContainingIgnoreCase(String name);
}
