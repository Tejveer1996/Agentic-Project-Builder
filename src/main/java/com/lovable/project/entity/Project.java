package com.lovable.project.entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Project {
    Long id;
    String name;
    Long ownerId;

    Boolean isPublic;

    Instant createdAt;
    Instant updatedAt;
    Instant deletedAt;
}
