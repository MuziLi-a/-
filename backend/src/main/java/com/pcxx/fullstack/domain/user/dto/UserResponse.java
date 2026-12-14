package com.pcxx.fullstack.domain.user.dto;

import com.pcxx.fullstack.domain.user.User;
import lombok.Data;

import java.time.Instant;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private Instant createdAt;

    public static UserResponse from(User user) {
        UserResponse response = new UserResponse();
        response.id = user.getId();
        response.username = user.getUsername();
        response.email = user.getEmail();
        response.createdAt = user.getCreatedAt();
        return response;
    }
}
