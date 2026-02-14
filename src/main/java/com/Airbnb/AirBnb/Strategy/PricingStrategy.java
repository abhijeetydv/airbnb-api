package com.Airbnb.AirBnb.Strategy;

import com.Airbnb.AirBnb.Entities.InventoryEntity;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(InventoryEntity inventory);
}
