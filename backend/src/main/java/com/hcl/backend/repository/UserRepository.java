package com.hcl.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hcl.backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
