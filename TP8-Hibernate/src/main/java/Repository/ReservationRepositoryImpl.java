package Repository;

import model.Reservation;

import javax.persistence.EntityManager;
import java.util.List;

public class ReservationRepositoryImpl {
    private final EntityManager em;

    public ReservationRepositoryImpl(EntityManager em) {
        this.em = em;
    }


    public Reservation save(Reservation reservation) {
        em.persist(reservation);
        return reservation;
    }

    public Reservation findById(Long id) {
        return em.find(Reservation.class, id);
    }


    public List<Reservation> findAll() {
        return em.createQuery("SELECT r FROM Reservation r", Reservation.class).getResultList();
    }
}
