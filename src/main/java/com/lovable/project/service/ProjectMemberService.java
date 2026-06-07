package com.lovable.project.service;


import com.lovable.project.dto.member.InviteMemberRequest;
import com.lovable.project.dto.member.MemberResponse;
import com.lovable.project.entity.ProjectMember;

import java.util.List;

public interface ProjectMemberService {
    List<ProjectMember> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, InviteMemberRequest request, Long userId);

    boolean deleteProjectMember(Long projectId, Long memberId, Long userId);
}
