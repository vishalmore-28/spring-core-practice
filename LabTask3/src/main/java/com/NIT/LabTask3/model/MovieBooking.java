package com.NIT.LabTask3.model;

import com.NIT.LabTask3.validation.BeanValidator;

/**
 * MovieBooking bean combining required constructor injection with optional setter injection.
 */
public class MovieBooking {

    private final int bookingId;
    private final String movieName;
    private String theaterName;
    private int seatNumber;
    private String showTime;

    public MovieBooking(int bookingId, String movieName) {
        this.bookingId = BeanValidator.requirePositive(bookingId, "bookingId");
        this.movieName = BeanValidator.requireNonBlank(movieName, "movieName");
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getTheaterName() {
        return theaterName;
    }

    public void setTheaterName(String theaterName) {
        this.theaterName = BeanValidator.requireNonBlank(theaterName, "theaterName");
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = BeanValidator.requirePositive(seatNumber, "seatNumber");
    }

    public String getShowTime() {
        return showTime;
    }

    public void setShowTime(String showTime) {
        this.showTime = BeanValidator.requireNonBlank(showTime, "showTime");
    }

    @Override
    public String toString() {
        return "MovieBooking [bookingId=" + bookingId + ", movieName=" + movieName
                + ", theaterName=" + theaterName + ", seatNumber=" + seatNumber + ", showTime=" + showTime + "]";
    }
}
