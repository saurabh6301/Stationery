package com.stationery.items;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@NoArgsConstructor
public class ProductDTO {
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
