package com.stationery.items;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    private String skuCode;

    private String brand;

    private String category;

    private String description;

    private BigDecimal purchasePrice;

    private BigDecimal sellingPrice;

    private BigDecimal discountPercentage;

    private Integer stockQuantity;

    private Integer minimumStockLevel;

    private String color;

    private String size;

    private String material;

    private String unit;

    private String supplierName;

    private String supplierContact;

    private Boolean active;
}