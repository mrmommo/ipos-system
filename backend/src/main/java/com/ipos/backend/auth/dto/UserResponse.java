package com.ipos.backend.auth.dto;

import com.ipos.backend.auth.entity.User;
import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private Boolean status;

    public static UserResponse from(User user) {

        UserResponse response =
                new UserResponse();

        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setStatus(user.getStatus());

        return response;
    }
}