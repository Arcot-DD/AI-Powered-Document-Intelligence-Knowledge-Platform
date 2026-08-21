package com.documentintelligence.service;

import com.documentintelligence.api.CreateUserRequest;
import com.documentintelligence.domain.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserServiceTest {

    private final UserService userService = new UserService();

    @Test
    void createsAndFindsUser() {
        User created = userService.create(new CreateUserRequest("Ada Lovelace", "ada@example.com"));

        assertThat(userService.findById(created.id())).isEqualTo(created);
        assertThat(userService.findAll()).containsExactly(created);
    }
}
