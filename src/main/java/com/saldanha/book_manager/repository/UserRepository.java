package com.saldanha.book_manager.repository;

import com.saldanha.book_manager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    User findByUserId(UUID userId);


}