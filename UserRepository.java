 package com.minijira.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.minijira.taskmanager.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    
}


//findByEmail(String email);---means---SELECT * FROM users WHERE email = ?