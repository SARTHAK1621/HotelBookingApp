package com.airBnb.airBnbApp.service;

import com.airBnb.airBnbApp.entity.Booking;

public interface CheckoutService {
    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);
}
