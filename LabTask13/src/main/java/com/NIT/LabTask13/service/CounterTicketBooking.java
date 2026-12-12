package com.NIT.LabTask13.service;

import org.springframework.stereotype.Component;

@Component("counterTicketBooking")
public class CounterTicketBooking implements TicketBookingService {

    @Override
    public String bookTicket() {
        return "Ticket booked successfully through Counter Booking.";
    }
}
