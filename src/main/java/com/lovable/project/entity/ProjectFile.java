package com.lovable.project.entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectFile {
    Long id;
    Project project;
    String path;
    String minIoObjectKey;

    Long createdBy;
    Long updatedBy;

    Instant createdAt;
    Instant updatedAt;
}
