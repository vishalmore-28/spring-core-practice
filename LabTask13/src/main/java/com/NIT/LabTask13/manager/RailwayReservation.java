package com.NIT.LabTask13.manager;

import com.NIT.LabTask13.service.TicketBookingService;
import com.NIT.LabTask13.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class RailwayReservation {

    private String passengerName = "Vishal";
    private int trainNumber = 12702;
    private TicketBookingService bookingService;

    public void setPassengerName(String passengerName) {
        this.passengerName = BeanValidator.requireNonBlank(passengerName, "passengerName");
    }

    public void setTrainNumber(int trainNumber) {
        this.trainNumber = BeanValidator.requirePositiveInt(trainNumber, "trainNumber");
    }

    @Autowired
    @Qualifier("onlineTicketBooking")
    public void setBookingService(TicketBookingService bookingService) {
        this.bookingService = BeanValidator.requireNonNull(bookingService, "bookingService");
    }

    public String bookTicket() {
        return "Passenger: " + passengerName + ", Train: " + trainNumber + " | "
                + BeanValidator.requireNonNull(bookingService, "bookingService").bookTicket();
    }
}
