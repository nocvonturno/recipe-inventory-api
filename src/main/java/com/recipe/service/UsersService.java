package com.recipe.service;

import com.recipe.model.Users;
import com.recipe.repository.UsersRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsersService {
    @Autowired
    private UsersRepository usersRepository;

    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    public Users getUserById(UUID id) {
        return usersRepository.findById(id).orElse(null);
    }

    public Users createUser(Users user) {
        return usersRepository.save(user);
    }

    public Users updateUser(UUID id, Users userDetails) {
        Users user = usersRepository.findById(id).orElse(null);
        if (user != null) {
            // Update fields
            user.setEmail(userDetails.getEmail());
            user.setUsername(userDetails.getUsername());
            user.setPasswordHash(userDetails.getPasswordHash());
            return usersRepository.save(user);
        }
        return null;
    }

    public void deleteUser(UUID id) {
        usersRepository.deleteById(id);
    }
}
