package com.recipe.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "user_inventory")
@Data
public class UserInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private Users user;
    @ManyToOne
    @JoinColumn(name = "product_id", referencedColumnName = "id")
    private Products product;
    private Double quantity;
    private String unit;
    private Date expiryDate;
    private String location;
    private String notes;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    // Getters and Setters
}
