package com.lovable.project.entity;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Plan {
    Long id;

    String name;
    Long stripePriceId;

    Integer maxPreviews;
    Integer maxProjects;
    Integer maxTokensPerDay;

    Boolean unlimitedAi;
    Boolean active;
}
