package com.recipe.service;

import com.recipe.model.Products;
import com.recipe.repository.ProductsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductsService {
    @Autowired
    private ProductsRepository productsRepository;

    public List<Products> getAllProducts() {
        return productsRepository.findAll();
    }

    public Products getProductById(UUID id) {
        return productsRepository.findById(id).orElse(null);
    }

    public Products createProduct(Products product) {
        return productsRepository.save(product);
    }

    public Products updateProduct(UUID id, Products productDetails) {
        Products product = productsRepository.findById(id).orElse(null);
        if (product != null) {
            // Update fields
            product.setName(productDetails.getName());
            product.setBrand(productDetails.getBrand());
            product.setDescription(productDetails.getDescription());
            product.setCategory(productDetails.getCategory());
            product.setUnit(productDetails.getUnit());
            return productsRepository.save(product);
        }
        return null;
    }

    public void deleteProduct(UUID id) {
        productsRepository.deleteById(id);
    }
}
