package com.e_commerce.auth.controller;

import com.e_commerce.auth.dto.*;
import com.e_commerce.auth.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name="Authentication")
public class AuthController {
    private  AuthService service;
    @PostMapping("/register") public AuthResponse register(@Valid @RequestBody RegisterRequest request){return service.register(request);}
    @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest request){return service.login(request);}
}
