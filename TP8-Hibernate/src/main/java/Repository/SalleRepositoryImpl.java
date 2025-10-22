package Repository;

import model.Salle;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SalleRepositoryImpl {

    private final EntityManager em;

    public SalleRepositoryImpl(EntityManager em) {
        this.em = em;
    }


    public Salle save(Salle salle) {
        em.persist(salle);
        return salle;
    }


    public Salle findById(Long id) {
        return em.find(Salle.class, id);
    }


    public List<Salle> findAll() {
        return em.createQuery("SELECT s FROM Salle s", Salle.class).getResultList();
    }


    public List<Salle> findByCriteria(Map<String, Object> criteria) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Salle> cq = cb.createQuery(Salle.class);
        Root<Salle> salle = cq.from(Salle.class);
        List<Predicate> predicates = new ArrayList<>();

        if (!criteria.containsKey("capacite")) {
        } else {
            predicates.add(cb.greaterThanOrEqualTo(salle.get("capacite"), (Integer) criteria.get("capacite")));
        }

        cq.where(predicates.toArray(new Predicate[0]));
        return em.createQuery(cq).getResultList();
    }
}
