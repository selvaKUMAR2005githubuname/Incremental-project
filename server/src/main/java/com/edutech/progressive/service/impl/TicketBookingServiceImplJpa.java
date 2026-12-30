package com.edutech.progressive.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.TicketBooking;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.repository.TicketBookingRepository;
import com.edutech.progressive.service.TicketBookingService;

@Service
public class TicketBookingServiceImplJpa implements TicketBookingService {

    @Autowired
    private TicketBookingRepository ticketBookingRepository;

    @Autowired
    private MatchRepository matchRepository;

    @Override
    public List<TicketBooking> getAllTicketBookings() {
        return ticketBookingRepository.findAll();
    }

    @Override
    public int createBooking(TicketBooking ticketBooking) {

        if (ticketBooking == null || ticketBooking.getMatch() == null) {
            throw new IllegalArgumentException(
                    "Match details are required");
        }

        int matchId = ticketBooking.getMatch().getMatchId();

        Match match = matchRepository.findById(matchId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Match not found with ID: " + matchId));

        if (match.getStatus() != null &&
                !"Scheduled".equals(match.getStatus())) {
            throw new IllegalArgumentException(
                    "Tickets can only be booked for Scheduled matches");
        }

        ticketBooking.setMatch(match);

        TicketBooking savedBooking =
                ticketBookingRepository.save(ticketBooking);

        return savedBooking.getBookingId();
    }

    @Override
    public void cancelBooking(int bookingId) {
        ticketBookingRepository.deleteById(bookingId);
    }

    @Override
    public List<TicketBooking> getBookingsByUserEmail(String email) {
        return ticketBookingRepository.findByEmail(email);
    }
}