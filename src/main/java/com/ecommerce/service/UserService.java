package com.ecommerce.service;

import com.ecommerce.model.dto.UserRegisterRequest;
import com.ecommerce.model.entity.User;

public interface UserService {

    User register(UserRegisterRequest request);

    String login(String username, String password);

    User getUserById(Long id);

    boolean existsByUsername(String username);
}
