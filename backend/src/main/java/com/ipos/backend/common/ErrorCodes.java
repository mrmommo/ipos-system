package com.ipos.backend.common;

public final class ErrorCodes {
    private ErrorCodes() {}

    // Chung
    public static final String VALIDATION_ERROR = "VALIDATION_ERROR";
    public static final String INVALID_REQUEST_BODY = "INVALID_REQUEST_BODY";
    public static final String INTERNAL_ERROR = "INTERNAL_ERROR";

    // Product
    public static final String PRODUCT_CODE_REQUIRED = "product.code.required";
    public static final String PRODUCT_CODE_MAX_LENGTH = "product.code.max_length";
    public static final String PRODUCT_CODE_DUPLICATE = "product.code.duplicate";
    public static final String PRODUCT_NAME_REQUIRED = "product.name.required";
    public static final String PRODUCT_PRICE_REQUIRED = "product.price.required";
    public static final String PRODUCT_PRICE_MIN = "product.price.min";
    public static final String PRODUCT_COST_PRICE_MIN = "product.cost_price.min";
    public static final String PRODUCT_STOCK_MIN = "product.stock.min";
    public static final String PRODUCT_NOT_FOUND = "product.not_found";
}