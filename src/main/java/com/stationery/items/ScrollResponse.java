package com.stationery.items;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Builder
public class ScrollResponse {

    private List<ProductDTO> products;
    private String scrollId;
    private Boolean hasNext;
    private Integer pageSize;

}
