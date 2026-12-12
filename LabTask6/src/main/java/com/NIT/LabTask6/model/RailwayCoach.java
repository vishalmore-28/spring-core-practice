package com.NIT.LabTask6.model;

import com.NIT.LabTask6.validation.CollectionValidator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

public class RailwayCoach {

    private List<String> passengers;
    private Vector<String> facilities;
    private Set<String> reservedSeats;
    private LinkedHashSet<String> coachTypes;
    private Map<String, String> seatPassengers;

    public List<String> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<String> passengers) {
        this.passengers = CollectionValidator.requireNonEmptyList(passengers, "passengers");
    }

    public Vector<String> getFacilities() {
        return facilities;
    }

    public void setFacilities(Vector<String> facilities) {
        this.facilities = CollectionValidator.requireNonEmptyVector(facilities, "facilities");
    }

    public Set<String> getReservedSeats() {
        return reservedSeats;
    }

    public void setReservedSeats(Set<String> reservedSeats) {
        this.reservedSeats = CollectionValidator.requireNonEmptySet(reservedSeats, "reservedSeats");
    }

    public LinkedHashSet<String> getCoachTypes() {
        return coachTypes;
    }

    public void setCoachTypes(LinkedHashSet<String> coachTypes) {
        this.coachTypes = new LinkedHashSet<>(
                CollectionValidator.requireNonEmptySet(coachTypes, "coachTypes"));
    }

    public Map<String, String> getSeatPassengers() {
        return seatPassengers;
    }

    public void setSeatPassengers(Map<String, String> seatPassengers) {
        this.seatPassengers = CollectionValidator.requireNonEmptyMap(seatPassengers, "seatPassengers");
    }

    @Override
    public String toString() {
        return "RailwayCoach [passengers=" + passengers + ", facilities=" + facilities
                + ", reservedSeats=" + reservedSeats + ", coachTypes=" + coachTypes
                + ", seatPassengers=" + seatPassengers + "]";
    }
}
