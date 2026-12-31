package com.example.demo.security.repository;

import java.util.Optional;

import com.example.demo.security.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecurityUserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
