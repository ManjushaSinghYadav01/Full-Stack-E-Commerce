package com.e_commerce.auth.repository;

import com.e_commerce.auth.model.Credential;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CredentialRepository extends JpaRepository<Credential,Long> { Optional<Credential> findByEmail(String email); }
