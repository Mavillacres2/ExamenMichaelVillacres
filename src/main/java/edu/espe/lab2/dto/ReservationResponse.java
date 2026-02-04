package edu.espe.lab2.dto;

public class ReservationResponse {

    private final String roomId;
    private final double hours;

    public ReservationResponse(String roomId, double hours) {
        this.roomId = roomId;
        this.hours = hours;
    }

    public String getRoomId() {
        return roomId;
    }

    public double getHours() {
        return hours;
    }
}
