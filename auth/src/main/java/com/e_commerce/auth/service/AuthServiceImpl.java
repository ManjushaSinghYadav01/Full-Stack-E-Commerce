package com.e_commerce.auth.service;

import com.e_commerce.auth.client.UserClient;
import com.e_commerce.auth.dto.*;
import com.e_commerce.auth.exception.InvalidCredentialsException;
import com.e_commerce.auth.model.Credential;
import com.e_commerce.auth.repository.CredentialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private  CredentialRepository repository;
    private  UserClient userClient;
    private  BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (repository.findByEmail(request.getEmail()).isPresent()) throw new InvalidCredentialsException("Email already registered");
        Map<String,Object> user = new HashMap<>();
        user.put("name",request.getName()); user.put("email",request.getEmail()); user.put("password",request.getPassword());
        userClient.createUser(user);
        Credential credential=new Credential(); credential.setEmail(request.getEmail()); credential.setPassword(encoder.encode(request.getPassword()));
        repository.save(credential);
        return new AuthResponse("Registration successful",request.getEmail());
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Credential credential=repository.findByEmail(request.getEmail()).orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));
        if(!encoder.matches(request.getPassword(),credential.getPassword())) throw new InvalidCredentialsException("Invalid email or password");
        return new AuthResponse("Login successful",request.getEmail());
    }
}
