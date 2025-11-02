package com.example.productservice;

import com.example.productservice.model.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadData() {
        return args -> {
            List<Product> products = new ArrayList<>();
            products.add(new Product("1", "Laptop", 1200));
            products.add(new Product("2", "Phone", 800));

            // Affiche les produits pour vérifier
            products.forEach(System.out::println);
        };
    }
}
