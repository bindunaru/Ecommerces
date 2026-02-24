package com.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.ecommerce.entity.User;

public interface UserRepository extends JpaRepository<User, Long> 
{
    Optional<User> findByEmailAndPassword(String email, String password);
    Optional<User> findByEmail(String email);
}