package com.vinicius.khcompletion.controllers;

import com.vinicius.khcompletion.dtos.auth.LoginRequest;
import com.vinicius.khcompletion.dtos.auth.RegisterRequest;
import com.vinicius.khcompletion.dtos.auth.UserResponse;
import com.vinicius.khcompletion.services.AuthService;
import com.vinicius.khcompletion.util.Constants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(Constants.API + "auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request)
                .map(user -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(user))
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.CONFLICT)
                        .build());
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .build());
    }
}
