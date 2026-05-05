package com.example.cpsecond.service;

import com.example.cpsecond.model.Product;
import com.example.cpsecond.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public Product update(Product product) {
        Product entity = repository.findById(product.getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(product.getPrice());
        entity.setQuantity(product.getQuantity());
        entity.setCategory(product.getCategory());

        return repository.save(entity);
    }

    public void delete(Long id) {
        Product entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        repository.delete(entity);
    }
}