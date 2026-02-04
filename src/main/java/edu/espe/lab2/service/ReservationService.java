package edu.espe.lab2.service;

import edu.espe.lab2.dto.ReservationResponse;
import edu.espe.lab2.model.RoomReservation;
import edu.espe.lab2.repository.ReservationRepository;


public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final UserPolicyClient userPolicyClient;


    public ReservationService(ReservationRepository  reservationRepository, UserPolicyClient userPolicyClient) {
        this.reservationRepository = reservationRepository;
        this.userPolicyClient = userPolicyClient;
    }

    public ReservationResponse createReservation(String reservedByEmail, double initialHours ) {
        if (reservedByEmail == null || reservedByEmail.isEmpty() || !reservedByEmail.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        if (initialHours< 0 || initialHours >= 8) {
            throw new IllegalArgumentException("Initial hours cannot be negative or range");
        }

        if(userPolicyClient.isBlocked(reservedByEmail)) {
            throw new IllegalArgumentException("User blocked");
        }

        if (reservationRepository.existsReservedByEmail(reservedByEmail)) {
            throw new IllegalArgumentException("Reservation already exists");
        }

        RoomReservation reservation = new RoomReservation(reservedByEmail, initialHours);
        RoomReservation save = reservationRepository.save(reservation);

        return new ReservationResponse(save.getId(), save.getHours());
    }

}
