// File: src/main/java/com/scms/repository/UserRepository.java
package com.scms.repository;

import com.scms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsernameAndPassword(String username, String password);
}