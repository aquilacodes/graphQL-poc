package com.example.graphqlpoc.resolver;

import com.example.graphqlpoc.domain.User;
import com.example.graphqlpoc.service.UserService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserResolver {

    private final UserService service;

    public UserResolver(UserService service) {
        this.service = service;
    }

    @QueryMapping
    public List<User> users() {
        return service.getAllUsers();
    }

    @QueryMapping
    public User userById(@Argument Long id) {
        return service.getUserById(id);
    }

    @MutationMapping
    public User createUser(@Argument CreateUserInput input) {
        return service.createUser(input.getName(), input.getEmail());
    }
}
