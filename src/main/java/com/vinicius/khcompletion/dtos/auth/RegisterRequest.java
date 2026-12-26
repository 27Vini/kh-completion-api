package com.vinicius.khcompletion.dtos.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank
        @Size(max = 100)
        String name,

        @NotBlank
        @Size(min = 8, max = 64)
        String password
) {}