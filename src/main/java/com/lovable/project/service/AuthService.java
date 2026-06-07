package com.lovable.project.service;


import com.lovable.project.dto.auth.AuthResponse;
import com.lovable.project.dto.auth.LoginRequest;
import com.lovable.project.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
