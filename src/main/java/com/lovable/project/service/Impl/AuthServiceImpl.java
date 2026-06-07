package com.lovable.project.service.Impl;

import com.lovable.project.dto.auth.AuthResponse;
import com.lovable.project.dto.auth.LoginRequest;
import com.lovable.project.dto.auth.SignupRequest;
import com.lovable.project.service.AuthService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signup(SignupRequest request) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
