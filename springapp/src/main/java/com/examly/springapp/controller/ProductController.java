package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // DAY 10 - ADD PRODUCT
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product saved = productService.addProduct(product);
        return ResponseEntity.status(201).body(saved);
    }

    // DAY 10 - GET ALL PRODUCTS
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // DAY 10 - GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    // DAY 10 - UPDATE PRODUCT
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
        @PathVariable Long id,
        @RequestBody Product product) {

            Product updated = productService.updateProduct(id, product);
            if (updated == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(updated);
        }

        // DAY 9 - PAGINATION
        @GetMapping("/page/{page}/{size}")
        public ResponseEntity<Page<Product>> getProductsWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

                return ResponseEntity.ok(
                    productService.getProductsWithPagination(page, size)
                );
            }

            // DAY 12 - FILTER BY CATEGORY
            @GetMapping("/category/{categoryName}")
            public ResponseEntity<List<Product>> getProductsByCategory(
                @PathVariable String categoryName) {

                    List<Product> products =
                    productService.getProductsByCategoryName(categoryName);

                    if (products.isEmpty()) {
                        return ResponseEntity.notFound().build();
                    }
                    return ResponseEntity.ok(products);
                }

                // DAY 12 - FILTER BY PRODUCT NAME
                @GetMapping("/name/{productName}")
                public ResponseEntity<?> getProductByName(
                    @PathVariable String productName) {

                        Product product =
                        productService.getProductByName(productName);

                        if (product == null) {
                            return ResponseEntity.status(404).body("No products found with name: " + productName);
                        }
                        return ResponseEntity.ok(java.util.Arrays.asList(product));
                    }
                }
                