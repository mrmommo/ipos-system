package com.ipos.backend.product.dto;

import com.ipos.backend.common.ErrorCodes;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    @NotBlank(message = ErrorCodes.PRODUCT_CODE_REQUIRED)
    @Size(max = 50, message = ErrorCodes.PRODUCT_CODE_MAX_LENGTH)
    private String productCode;

    @NotBlank(message = ErrorCodes.PRODUCT_NAME_REQUIRED)
    private String productName;

    @NotNull(message = ErrorCodes.PRODUCT_PRICE_REQUIRED)   // BigDecimal dùng @NotNull, không dùng @NotBlank
    @DecimalMin(value = "0.0", message = ErrorCodes.PRODUCT_PRICE_MIN)
    private BigDecimal price;

    @DecimalMin(value = "0.0", message = ErrorCodes.PRODUCT_COST_PRICE_MIN)
    private BigDecimal costPrice;

    @Min(value = 0, message = ErrorCodes.PRODUCT_STOCK_MIN)
    private Integer stockQuantity;

    private String unit;

    private Boolean active;
}