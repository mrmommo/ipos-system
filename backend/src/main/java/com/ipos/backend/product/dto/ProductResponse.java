package com.ipos.backend.product.dto;

import com.ipos.backend.inventory.entity.Product;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long id;
    private String productCode;
    private String productName;
    private BigDecimal price;
    private BigDecimal costPrice;
    private Integer stockQuantity;
    private String unit;
    private Boolean active;

    public static ProductResponse from(Product p) {
        ProductResponse r = new ProductResponse();
        r.setId(p.getId());
        r.setProductCode(p.getProductCode());
        r.setProductName(p.getProductName());
        r.setPrice(p.getPrice());
        r.setCostPrice(p.getCostPrice());
        r.setUnit(p.getUnit());
        r.setActive(p.getActive());
        return r;
    }
}