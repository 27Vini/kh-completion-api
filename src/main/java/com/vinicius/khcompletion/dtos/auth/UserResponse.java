package com.vinicius.khcompletion.dtos.auth;

import com.vinicius.khcompletion.entities.AppUser;

public record UserResponse(
        Long id,
        String name
) {
    public static UserResponse from(AppUser user) {
        return new UserResponse(user.getId(), user.getName());
    }
}
