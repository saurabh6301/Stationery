package com.stationery.items;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ScrollResponse getAllProducts(String search, String brand,String productName,String category,
                                          BigDecimal purchasePrice, String color,String scrollId , Integer pageSize , String sortBy , String sortDirection) {
        return productService.getAllWithScroll(search,brand,productName,category,
                purchasePrice,color,scrollId , pageSize , sortBy , sortDirection);
    }
}
