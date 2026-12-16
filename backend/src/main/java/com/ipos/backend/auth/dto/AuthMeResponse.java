package com.ipos.backend.auth.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AuthMeResponse {

    private Long id;

    private String username;

    private List<String> roles;
}