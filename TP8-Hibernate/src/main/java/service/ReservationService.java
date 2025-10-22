package service;

import model.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation createReservation(Reservation reservation);
    Reservation findReservationById(Long id);
    List<Reservation> findAllReservations();
}
