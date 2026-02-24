package com.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void register(User user) 
    {
        userRepository.save(user);
    }
    public User findByEmail(String email)
    {
        return userRepository.findByEmail(email).orElse(null);
    }

    public User login(String email, String password)
    {
        return userRepository.findByEmailAndPassword(email, password).orElse(null);
    }

    public User getUserById(Long id)
    {
        return userRepository.findById(id).orElse(null);
    }

}