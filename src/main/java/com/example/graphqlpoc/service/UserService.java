package com.example.graphqlpoc.service;

import com.example.graphqlpoc.domain.User;
import com.example.graphqlpoc.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User createUser(String name, String email) {
        return repository.save(new User(name, email));
    }

    public User getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
