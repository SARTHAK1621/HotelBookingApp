package com.airBnb.airBnbApp.strategy;

import com.airBnb.airBnbApp.entity.Inventory;

import java.math.BigDecimal;

public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}

