package com.mechanicapp.ejb;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import com.mechanicapp.entity.Proprietar;

@Stateless
public class ProprietarService {

    @PersistenceContext(unitName = "PostgreSQLDS")
    private EntityManager em;

    public Proprietar create(Proprietar p) {
        em.persist(p);
        em.flush();
        return p;
    }

    public Proprietar findById(Long id) {
        return em.find(Proprietar.class, id);
    }

    public List<Proprietar> findAll() {
        TypedQuery<Proprietar> q = em.createNamedQuery("Proprietar.findAll", Proprietar.class);
        return q.getResultList();
    }

    public List<Proprietar> findByMarca(String marca) {
        TypedQuery<Proprietar> q = em.createNamedQuery("Proprietar.findByMarca", Proprietar.class);
        q.setParameter("marca", marca);
        return q.getResultList();
    }

    public Proprietar update(Proprietar p) {
        return em.merge(p);
    }

    public void delete(Long id) {
        Proprietar p = em.find(Proprietar.class, id);
        if (p != null) {
            em.remove(p);
        }
    }
}