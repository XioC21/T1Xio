package org.example.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.entity.Estudiante;

public class EstudianteService {
    private EntityManager em;

    public EstudianteService(EntityManager em) {
        this.em = em;
    }

    public void registrar(Estudiante estudiante) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(estudiante);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }
}