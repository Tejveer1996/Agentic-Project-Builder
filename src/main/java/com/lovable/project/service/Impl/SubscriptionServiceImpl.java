package com.lovable.project.service.Impl;

import com.lovable.project.dto.subscription.CheckoutRequest;
import com.lovable.project.dto.subscription.CheckoutResponse;
import com.lovable.project.dto.subscription.PortalResponse;
import com.lovable.project.dto.subscription.SubscriptionResponse;
import com.lovable.project.service.SubscriptionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}
