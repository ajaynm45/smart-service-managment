package com.smart_service_management.controller;

import com.smart_service_management.dto.request.LoginRequest;
import com.smart_service_management.dto.request.UserRegisterRequest;
import com.smart_service_management.dto.response.LoginResponse;
import com.smart_service_management.dto.response.UserRegisterResponse;
import com.smart_service_management.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponse> register(
            @Valid @RequestBody UserRegisterRequest registerRequest){

        return new ResponseEntity<>(
                userService.registerUser((registerRequest)),
                HttpStatus.CREATED
        );

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }
}
