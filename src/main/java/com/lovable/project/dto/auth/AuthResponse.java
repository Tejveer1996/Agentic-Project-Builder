package com.lovable.project.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
) {

}
