package com.lovable.project.entity;

import com.lovable.project.enums.ProjectRole;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectMember {
    ProjectMemberId projectMemberId;

    Project project;
    User user;

    ProjectRole projectRole;

    Long invitedBy;
    Instant invitedAt;
    Instant acceptedAt;
}
