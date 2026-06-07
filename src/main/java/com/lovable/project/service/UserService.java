package com.lovable.project.service;


import com.lovable.project.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
