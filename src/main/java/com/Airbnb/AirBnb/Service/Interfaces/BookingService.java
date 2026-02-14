package com.Airbnb.AirBnb.Service.Interfaces;

import com.Airbnb.AirBnb.Dto.BookingDTO;
import com.Airbnb.AirBnb.Dto.BookingRequest;
import com.Airbnb.AirBnb.Dto.GuestDTO;
import com.Airbnb.AirBnb.Dto.HotelReportDTO;
import com.Airbnb.AirBnb.Enums.BookingStatus;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {
    BookingDTO initialiseBooking(BookingRequest bookingRequest);

    BookingDTO addGuests(Long bookingId, List<GuestDTO> guestDtoList);

    String initiatePayments(Long bookingId);

    void capturePayment(Event event);

    void cancelBooking(Long bookingId);

    BookingStatus getBookingStatus(Long bookingId);

    List<BookingDTO> getAllBookingsByHotelId(Long hotelId);

    HotelReportDTO getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDTO> getMyBookings();
}
