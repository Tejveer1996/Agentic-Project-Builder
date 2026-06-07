package com.lovable.project.dto.member;

import com.lovable.project.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
