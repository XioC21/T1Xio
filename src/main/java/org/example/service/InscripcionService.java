package org.example.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.entity.Inscripcion;

public class InscripcionService {
    private EntityManager em;

    public InscripcionService(EntityManager em) {
        this.em = em;
    }

    public void registrar(Inscripcion inscripcion) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(inscripcion);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }
}