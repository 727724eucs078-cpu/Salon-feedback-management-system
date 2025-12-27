package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    // DAY 10 - ADD PRODUCT
    @Override
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    // DAY 10 - GET ALL PRODUCTS
    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // DAY 10 - GET PRODUCT BY ID
    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    // DAY 10 - UPDATE PRODUCT
    @Override
    public Product updateProduct(Long id, Product product) {
        Product existing = productRepo.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setProductName(product.getProductName());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());

        return productRepo.save(existing);
    }

    // DAY 9 - PAGINATION + SORTING
    @Override
    public Page<Product> getProductsWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by("id").ascending()
        );
        return productRepo.findAll(pageable);
    }

    // DAY 12 - FILTER BY CATEGORY NAME
    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepo.findByCategory_CategoryName(categoryName);
    }

    // DAY 12 - FILTER BY PRODUCT NAME
    @Override
    public Product getProductByName(String productName) {
        return productRepo.findByProductName(productName);
    }
}
