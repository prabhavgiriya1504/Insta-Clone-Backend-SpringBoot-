package com.instaapi.service;

import com.instaapi.models.User;

public interface AuthService {

    User register(User user);

    String login(String email, String password);
}
