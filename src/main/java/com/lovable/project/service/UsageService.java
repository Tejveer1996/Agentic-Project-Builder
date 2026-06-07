package com.lovable.project.service;

import com.lovable.project.dto.subscription.PlanLimitsResponse;
import com.lovable.project.dto.subscription.UsageTodayResponse;

public interface UsageService {
     UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
