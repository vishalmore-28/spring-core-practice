package com.NIT.LabTask8.model;

import com.NIT.LabTask8.validation.BeanValidator;

public class MovieTicket {

    private int ticketId;
    private String movieName;
    private String customerName;
    private String seatNumber;

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = BeanValidator.requirePositiveInt(ticketId, "ticketId");
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = BeanValidator.requireNonBlank(movieName, "movieName");
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = BeanValidator.requireNonBlank(seatNumber, "seatNumber");
    }

    @Override
    public String toString() {
        return "MovieTicket [ticketId=" + ticketId + ", movieName=" + movieName
                + ", customerName=" + customerName + ", seatNumber=" + seatNumber + "]";
    }
}
