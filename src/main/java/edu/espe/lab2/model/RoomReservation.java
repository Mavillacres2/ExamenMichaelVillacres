package edu.espe.lab2.model;

import java.util.UUID;

public class RoomReservation {

    private String id;
    private String roomCode;
    private String reservedByEmail;
    private double hours ;
    private String status;

    public RoomReservation(String reservedByEmail, double hours) {
        this.id = UUID.randomUUID().toString();
        this.reservedByEmail = reservedByEmail;
        this.hours = hours;
    }

    public String getId() {
        return id;
    }

    public String getReservedByEmail() {
        return reservedByEmail;
    }

    public double getHours() {
        return hours;
    }
}
