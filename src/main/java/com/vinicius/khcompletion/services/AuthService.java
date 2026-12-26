package com.vinicius.khcompletion.services;

import com.vinicius.khcompletion.dtos.auth.LoginRequest;
import com.vinicius.khcompletion.dtos.auth.RegisterRequest;
import com.vinicius.khcompletion.dtos.auth.UserResponse;
import com.vinicius.khcompletion.entities.AppUser;
import com.vinicius.khcompletion.exceptions.DomainException;
import com.vinicius.khcompletion.repositories.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Optional<UserResponse> register(RegisterRequest request) {
        String name = request.name().trim();

        if (appUserRepository.existsByName(name)) {
            throw new DomainException("The typed username already exists.");
        }

        AppUser user = new AppUser();
        user.setName(name);
        user.setPasswordHash(passwordEncoder.encode(request.password()));

        AppUser savedUser = appUserRepository.save(user);

        return Optional.of(UserResponse.from(savedUser));
    }

    @Transactional(readOnly = true)
    public Optional<UserResponse> login(LoginRequest request) {
        return appUserRepository.findByName(request.name().trim())
                .filter(user -> passwordEncoder.matches(
                        request.password(),
                        user.getPasswordHash()
                ))
                .map(UserResponse::from);
    }
}