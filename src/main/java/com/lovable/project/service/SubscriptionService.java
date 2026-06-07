package com.lovable.project.service;

import com.lovable.project.dto.subscription.CheckoutRequest;
import com.lovable.project.dto.subscription.CheckoutResponse;
import com.lovable.project.dto.subscription.PortalResponse;
import com.lovable.project.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
