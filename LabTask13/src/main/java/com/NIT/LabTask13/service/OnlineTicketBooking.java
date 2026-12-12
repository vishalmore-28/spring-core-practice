package com.NIT.LabTask13.service;

import org.springframework.stereotype.Component;

@Component("onlineTicketBooking")
public class OnlineTicketBooking implements TicketBookingService {

    @Override
    public String bookTicket() {
        return "Ticket booked successfully through Online Booking.";
    }
}
