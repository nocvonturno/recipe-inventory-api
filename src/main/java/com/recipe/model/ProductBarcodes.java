package com.recipe.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "product_barcodes")
@Data
public class ProductBarcodes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "id")
    private Products product;
    private String barcode;
    private String barcodeType;
    private boolean isPrimary;
    private ZonedDateTime createdAt;

    // Getters and Setters
}
