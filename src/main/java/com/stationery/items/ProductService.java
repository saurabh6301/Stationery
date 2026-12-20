package com.stationery.items;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    PageResponseDTO getAllProducts(String search, String brand, String productName, String category,
                                   BigDecimal purchasePrice, String color,Pageable pageable);
    public ScrollResponse getAllWithScroll(String search, String brand,String productName,String category,
                                           BigDecimal purchasePrice, String color,String scrollId , Integer pageSize , String sortBy , String sortDirection);
}
