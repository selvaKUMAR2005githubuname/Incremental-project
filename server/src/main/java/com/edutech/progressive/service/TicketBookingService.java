package com.edutech.progressive.service;

import java.util.List;
import com.edutech.progressive.entity.TicketBooking;

public interface TicketBookingService {

    List<TicketBooking> getAllTicketBookings();

    int createBooking(TicketBooking ticketBooking);

    void cancelBooking(int bookingId);

    List<TicketBooking> getBookingsByUserEmail(String email);
}