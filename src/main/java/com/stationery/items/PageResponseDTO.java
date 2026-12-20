package com.stationery.items;

import lombok.Data;

import java.util.List;

@Data
public class PageResponseDTO {

   private List<ProductDTO> products;
   private Integer pageNumber;
   private Integer pageSize;
   private Long totalElements;
   private Integer totalPages;

}
