package com.documentintelligence.service;

import com.documentintelligence.api.CreateUserRequest;
import com.documentintelligence.domain.User;
import com.documentintelligence.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final ConcurrentHashMap<UUID, User> users = new ConcurrentHashMap<>();

    public User create(CreateUserRequest request) {
        User user = new User(UUID.randomUUID(), request.name(), request.email());
        users.put(user.id(), user);
        return user;
    }

    public List<User> findAll() {
        return users.values().stream().toList();
    }

    public User findById(UUID id) {
        User user = users.get(id);
        if (user == null) {
            throw new ResourceNotFoundException("User not found: " + id);
        }
        return user;
    }
}
