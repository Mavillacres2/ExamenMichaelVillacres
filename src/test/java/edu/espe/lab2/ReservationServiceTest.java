package edu.espe.lab2;

import edu.espe.lab2.dto.ReservationResponse;
import edu.espe.lab2.model.RoomReservation;
import edu.espe.lab2.repository.ReservationRepository;
import edu.espe.lab2.service.ReservationService;

import edu.espe.lab2.service.UserPolicyClient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

//MICHAEL VILLACRES

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ReservationServiceTest {

    private ReservationService reservationService;
    private ReservationRepository reservationRepository;
    private UserPolicyClient userPolicyClient;


    @BeforeEach
    public void setup() {
        reservationRepository = Mockito.mock(ReservationRepository.class);
        userPolicyClient = Mockito.mock(UserPolicyClient.class);
        reservationService = new ReservationService(reservationRepository, userPolicyClient);
    }

    @Test
    void createReservation_validData_shouldSaveAndReturnResponse() {
        //Arrange
        String email = "michael@espe.edu.ec";
        double hours = 4.0;

        when(reservationRepository.existsReservedByEmail(email)).thenReturn(Boolean.FALSE);
        when(userPolicyClient.isBlocked(email)).thenReturn(false);
        when(reservationRepository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        //Act
        ReservationResponse reservationResponse = reservationService.createReservation(email, hours);

        //Assert
        assertNotNull(reservationResponse);
        assertEquals(4.0, reservationResponse.getHours());

        verify(userPolicyClient).isBlocked(email);
        verify(reservationRepository).save(any(RoomReservation.class));
        verify(reservationRepository).existsReservedByEmail(email);
    }

    @Test
    void createReservation_invalidEmail_shouldThrow_andNotCallDependencies(){
        //Arrange
        String invalidEmail = "michael-espe.edu.ec";

        //Act+Assert
        assertThrows(IllegalArgumentException.class, () -> reservationService.createReservation(invalidEmail, 4.0));

        //No debe llamar a ninguna dependencia porque falla la validacion
        verifyNoInteractions(reservationRepository, userPolicyClient);
    }

    @Test
    void createReservation_invalidHours_shouldThrow_andNotCallDependencies(){
        //Arrange
        double invalidHours = 20.0;

        //Act+Assert
        assertThrows(IllegalArgumentException.class, () -> reservationService.createReservation("michael@espe.edu.ec", invalidHours));

        //No debe llamar a ninguna dependencia porque falla la validacion
        verifyNoInteractions(reservationRepository, userPolicyClient);
    }

    @Test
    void createReservation_whenAlreadyExists_shouldThrow() {
        //Arrange
        String email = "michael@espe.edu.ec";
        double hours = 5.0;

        when (reservationRepository.existsReservedByEmail(email)).thenReturn(Boolean.TRUE);

        //Act + Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> reservationService.createReservation(email, hours)
        );

        assertEquals("Reservation already exists", exception.getMessage());

        verify(reservationRepository).existsReservedByEmail(email);
        verifyNoInteractions(userPolicyClient);
        verify(reservationRepository, never()).save(any());
    }

}
