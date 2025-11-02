package com.example.productservice.controller;

import com.example.productservice.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products = new ArrayList<>(
            List.of(
                    new Product("1", "Laptop", 1200),
                    new Product("2", "Phone", 800)
            )
    );

    @GetMapping
    public List<Product> getAll() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable String id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Product add(@RequestBody Product product) {
        products.add(product);
        return product; // <-- important: return the added product
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        boolean removed = products.removeIf(p -> p.getId().equals(id));
        return removed ? "Product deleted" : "Product not found";
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable String id, @RequestBody Product updatedProduct) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                if (updatedProduct.getName() != null) p.setName(updatedProduct.getName());
                if (updatedProduct.getPrice() != 0) p.setPrice(updatedProduct.getPrice());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

}
