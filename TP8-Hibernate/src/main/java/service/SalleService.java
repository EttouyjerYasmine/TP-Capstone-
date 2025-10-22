package service;

import model.Salle;

import java.util.List;

public interface SalleService {
    Salle createSalle(Salle salle);
    Salle findSalleById(Long id);
    List<Salle> findAllSalles();
    List<Salle> findSallesByCriteria(Map<String, Object> criteria);
    PaginationResult<Salle> findSallesWithPagination(int page, int size);
    List<Salle> findAvailableSalles(LocalDateTime start, LocalDateTime end);
}