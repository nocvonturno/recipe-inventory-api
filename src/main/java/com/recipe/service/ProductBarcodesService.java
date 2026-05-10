package com.recipe.service;

import com.recipe.model.ProductBarcodes;
import com.recipe.repository.ProductBarcodesRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductBarcodesService {
    @Autowired
    private ProductBarcodesRepository productBarcodesRepository;

    public List<ProductBarcodes> getAllProductBarcodes() {
        return productBarcodesRepository.findAll();
    }

    public ProductBarcodes getProductBarcodeById(UUID id) {
        return productBarcodesRepository.findById(id).orElse(null);
    }

    public ProductBarcodes createProductBarcode(ProductBarcodes productBarcode) {
        return productBarcodesRepository.save(productBarcode);
    }

    public ProductBarcodes updateProductBarcode(UUID id, ProductBarcodes productBarcodeDetails) {
        ProductBarcodes productBarcode = productBarcodesRepository.findById(id).orElse(null);
        if (productBarcode != null) {
            // Update fields
            productBarcode.setBarcode(productBarcodeDetails.getBarcode());
            productBarcode.setBarcodeType(productBarcodeDetails.getBarcodeType());
            productBarcode.setPrimary(productBarcodeDetails.isPrimary());
            return productBarcodesRepository.save(productBarcode);
        }
        return null;
    }

    public void deleteProductBarcode(UUID id) {
        productBarcodesRepository.deleteById(id);
    }
}
