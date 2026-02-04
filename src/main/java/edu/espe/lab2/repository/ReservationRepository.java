package edu.espe.lab2.repository;

import edu.espe.lab2.model.RoomReservation;
import java.util.Optional;

public interface ReservationRepository {

    RoomReservation save (RoomReservation reservation);
    Optional<RoomReservation> findById(String id);
    boolean existsReservedByEmail(String reservedByEmail);
}
