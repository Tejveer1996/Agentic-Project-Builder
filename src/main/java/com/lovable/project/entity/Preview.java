package com.lovable.project.entity;

import com.lovable.project.enums.PreviewStatus;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Preview {
    Long id;

    Project project;
    String podName;
    String previewUrl;
    PreviewStatus previewStatus;

    Instant startedAt;
    Instant terminatedAt;
    Instant createdAt;
}
