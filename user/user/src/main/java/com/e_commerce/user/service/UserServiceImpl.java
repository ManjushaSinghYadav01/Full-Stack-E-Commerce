package com.e_commerce.user.service;

import com.e_commerce.user.dto.UserRequest;
import com.e_commerce.user.dto.UserResponse;
import com.e_commerce.user.exception.ResourceNotFoundException;
import com.e_commerce.user.model.User;
import com.e_commerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private  UserRepository repository;

    @Override
    public UserResponse create(UserRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + request.getEmail());
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        return toResponse(repository.save(user));
    }

    @Override
    public UserResponse getById(Long id) {
        return toResponse(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id)));
    }

    @Override
    public UserResponse getByEmail(String email) {
        return toResponse(repository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found: " + email)));
    }

    @Override
    public List<UserResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public UserResponse update(Long id, UserRequest request) {
        User user = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        return toResponse(repository.save(user));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("User not found: " + id);
        repository.deleteById(id);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}
