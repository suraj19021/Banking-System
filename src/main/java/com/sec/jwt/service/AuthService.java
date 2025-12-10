package com.sec.jwt.service;

import com.sec.jwt.model.User;

public interface AuthService {
    User registerUser(String username, String password);
    String login(String username, String password);
}