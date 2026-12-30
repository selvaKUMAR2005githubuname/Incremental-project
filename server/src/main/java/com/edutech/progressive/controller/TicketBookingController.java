package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.TicketBooking;
import com.edutech.progressive.service.TicketBookingService;

@RestController
@RequestMapping("/ticket")
public class TicketBookingController {

    @Autowired
    private TicketBookingService ticketBookingService;

    @GetMapping
    public ResponseEntity<List<TicketBooking>> getAllBookings() {
        try {
            List<TicketBooking> bookings =
                    ticketBookingService.getAllTicketBookings();

            return new ResponseEntity<>(bookings, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<Integer> createBooking(
            @RequestBody TicketBooking ticketBooking) {
        try {
            int bookingId =
                    ticketBookingService.createBooking(ticketBooking);

            return new ResponseEntity<>(
                    bookingId, HttpStatus.CREATED);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable int bookingId) {
        try {
            ticketBookingService.cancelBooking(bookingId);

            return new ResponseEntity<>(
                    HttpStatus.NO_CONTENT);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/user/{email}")
    public ResponseEntity<List<TicketBooking>> getBookingsByUserEmail(
            @PathVariable String email) {
        try {
            List<TicketBooking> bookings =
                    ticketBookingService.getBookingsByUserEmail(email);

            return new ResponseEntity<>(bookings, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}