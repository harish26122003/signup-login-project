package com.harizon.signlog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harizon.signlog.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);
}
