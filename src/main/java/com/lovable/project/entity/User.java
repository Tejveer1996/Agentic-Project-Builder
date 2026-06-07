package com.lovable.project.entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    Long id;
    String email;
    String passwordHash;
    String name;
    String avtarUrl;

    Instant createdAt;
    Instant updatedAt;
    Instant deletedAt;
}
