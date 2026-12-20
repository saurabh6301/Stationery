package com.stationery.items;

import com.stationery.items.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private  final ScrollPositionCodec scrollPositionCodec;

    @Override
    public PageResponseDTO getAllProducts(String search, String brand,String productName,String category,
                                          BigDecimal purchasePrice, String color ,Pageable pageable) {

        Page<Product> productPage = productRepository.findAll(JpaSpecification.build(search, brand,productName,category, purchasePrice,color),pageable);

        List<ProductDTO> products = productPage.getContent()
                .stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .toList();

        PageResponseDTO pageResponseDTO = new PageResponseDTO();

        pageResponseDTO.setProducts(products);
        pageResponseDTO.setPageNumber(productPage.getNumber());
        pageResponseDTO.setPageSize(productPage.getSize());
        pageResponseDTO.setTotalElements(productPage.getTotalElements());
        pageResponseDTO.setTotalPages(productPage.getTotalPages());

        return pageResponseDTO;
    }
    // Scroll-based pagination using ScrollPosition API
    @Override
    public ScrollResponse getAllWithScroll(String search, String brand,String productName,String category,
                                           BigDecimal purchasePrice, String color,String scrollId , Integer pageSize , String sortBy , String sortDirection){
        // Decode Scroll position

        ScrollPosition position = scrollPositionCodec.decode(scrollId);

        // Build filter specification

        Specification<Product> spec = JpaSpecification.build(search, brand,productName,category, purchasePrice,color);

        // Build dynamic sort

        Sort.Direction direction = sortDirection.equals("ASC") ?
                Sort.Direction.ASC : Sort.Direction.DESC;

        String sortValidation = validateAndMapSortField(sortBy);

        Sort sort;

        if(sortValidation.equals("id")){
            sort = Sort.by(direction,"id");
        }
        else {
            // Multi-field sort: primary field + productId for stable sorting
            sort = Sort.by(direction, sortValidation)
                    .and(Sort.by(direction, "id"));
        }
        // Fetch products using Window API with fluent query
        Window<Product> window = productRepository.findBy(
                spec,
                query -> query
                        .sortBy(sort)
                        .limit(pageSize)
                        .scroll(position)
        );
        List<ProductDTO> productDTOList = window.stream().map(product -> modelMapper.map(product,ProductDTO.class)).toList();

        String nextScrollId = null;
        if (!window.isEmpty() && window.hasNext()) {
            ScrollPosition nextPosition = window.positionAt(window.size() - 1);
            nextScrollId = scrollPositionCodec.encode(nextPosition);
        }
        return ScrollResponse.builder().products(productDTOList).scrollId(nextScrollId).hasNext(window.hasNext()).pageSize(pageSize).build();

    }
    private String validateAndMapSortField(String sortBy) {

        if (sortBy == null || sortBy.isBlank()) {
            return "id";
        }

        return switch (sortBy.toLowerCase()) {

            case "id", "productid" -> "id";

            case "productname", "name" -> "productName";

            case "skucode", "sku" -> "skuCode";

            case "brand" -> "brand";

            case "category" -> "category";

            case "description" -> "description";

            case "purchaseprice" -> "purchasePrice";

            case "sellingprice" -> "sellingPrice";

            case "discountpercentage", "discount" -> "discountPercentage";

            case "stockquantity", "stock" -> "stockQuantity";

            case "minimumstocklevel", "minstock" -> "minimumStockLevel";

            case "color" -> "color";

            case "size" -> "size";

            case "material" -> "material";

            case "unit" -> "unit";

            case "suppliername" -> "supplierName";

            case "suppliercontact" -> "supplierContact";

            case "active", "status" -> "active";

            default -> "id";
        };
    }

}