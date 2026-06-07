package com.lovable.project.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
