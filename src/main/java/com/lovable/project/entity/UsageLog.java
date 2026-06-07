package com.lovable.project.entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UsageLog {
    Long id;

    User user;
    Project project;

    String action;
    String metaData;

    Integer tokenUsed;
    Integer durationMs;

    Instant createdAt;
}
