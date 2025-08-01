package org.example.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.entity.Profesor;

public class ProfesorService {
    private EntityManager em;

    public ProfesorService(EntityManager em) {
        this.em = em;
    }

    public void registrar(Profesor profesor) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(profesor);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }
}