
package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.ecommerce.Repo.UserRepository;
import com.example.ecommerce.entity.User;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User createAdmin(User user) {

        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Username already exists"
            );
        }

        user.setRole("ADMIN");
        user.setEnabled(true);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public User deactivateUser(Long id) {

        User user = userRepository.findById(id).orElse(null);

        if (user != null) {
            user.setEnabled(false);
            return userRepository.save(user);
        }

        return null;
    }
    
    public User getUserById1(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public User updateUser(Long id, User updatedUser) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser != null) {
            existingUser.setUsername(updatedUser.getUsername());
            existingUser.setEmail(updatedUser.getEmail());

            return userRepository.save(existingUser);
        }

        return null;
    }
    public boolean login(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return false;
        }

        if (!user.isEnabled()) {
            return false;
        }

        return passwordEncoder.matches(password, user.getPassword());
    }
}

