package com.stationery.items;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class JpaSpecification {
    public static Specification<Product> build(String search, String brand,String productName,String category,
                                                BigDecimal purchasePrice, String color){
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (search != null && !search.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("productName")),
                                "%" + search.toLowerCase() + "%"
                        )
                );
            }

            if (brand != null && !brand.isBlank()) {
                predicates.add(
                        cb.equal(root.get("brand"), brand)
                );
            }

            if (category != null && !category.isBlank()) {
                predicates.add(
                        cb.equal(root.get("category"), category)
                );
            }

            if (purchasePrice != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("purchasePrice"),
                                purchasePrice
                        )
                );
            }

            if (color != null && !color.isBlank()) {
                predicates.add(
                        cb.equal(root.get("color"), color)
                );
            }
            if (productName != null && !productName.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("productName")),
                                "%" + productName.toLowerCase() + "%"
                        )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
