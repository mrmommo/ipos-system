package com.ipos.backend.common;

import java.util.List;

public record ApiErrorResponse(
        int status,
        String code,
        List<FieldError> errors
) {
    public record FieldError(String field, String code) {}

    public static ApiErrorResponse of(int status, String code) {
        return new ApiErrorResponse(status, code, List.of());
    }
}