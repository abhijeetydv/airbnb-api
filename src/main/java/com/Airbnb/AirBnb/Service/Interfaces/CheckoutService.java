package com.Airbnb.AirBnb.Service.Interfaces;


import com.Airbnb.AirBnb.Entities.BookingEntity;

public interface CheckoutService {

    String getCheckoutSession(BookingEntity booking, String successUrl, String failureUrl);

}
