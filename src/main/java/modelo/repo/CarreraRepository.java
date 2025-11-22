/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
import modelo.dominio.Carrera;
import modelo.repo.IRepository.ICarreraRepository;

/**
 *
 * @author Méndez
 */
// db/repo/CarreraRepository.java
public class CarreraRepository extends BaseJpaRepository implements ICarreraRepository {

    @Override
    public List<Carrera> findAll() {
        EntityManager em = em();
        try {
            TypedQuery<Carrera> q = em.createQuery(
                    "SELECT c FROM Carrera c ORDER BY c.id", Carrera.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Carrera> findByFacultadId(int idFacultad) {
        EntityManager em = em();
        try {
            TypedQuery<Carrera> q = em.createQuery(
                    "SELECT c FROM Carrera c WHERE c.facultad.id = :id ORDER BY c.nombre", Carrera.class);
            q.setParameter("id", idFacultad);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Carrera> findById(int id) {
        EntityManager em = em();
        try {
            return Optional.ofNullable(em.find(Carrera.class, id));
        } finally {
            em.close();
        }
    }

    // CRUD opcional
    public Carrera save(Carrera c) {
        EntityManager em = em();
        try {
            em.getTransaction().begin();
            if (c.getId() == null) {
                em.persist(c);
            } else {
                c = em.merge(c);
            }
            em.getTransaction().commit();
            return c;
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public void deleteById(int id) {
        EntityManager em = em();
        try {
            em.getTransaction().begin();
            Carrera ref = em.find(Carrera.class, id);
            if (ref != null) {
                em.remove(ref);
            }
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}
