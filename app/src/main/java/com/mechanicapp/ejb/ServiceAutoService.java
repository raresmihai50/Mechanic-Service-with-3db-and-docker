package com.mechanicapp.ejb;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import com.mechanicapp.entity.ServiceAuto;

@Stateless
public class ServiceAutoService {

    @PersistenceContext(unitName = "MSSQLDS")
    private EntityManager em;

    public ServiceAuto create(ServiceAuto s) {
        em.persist(s);
        em.flush();
        return s;
    }

    public ServiceAuto findById(Long id) {
        return em.find(ServiceAuto.class, id);
    }

    public List<ServiceAuto> findAll() {
        TypedQuery<ServiceAuto> q = em.createNamedQuery("ServiceAuto.findAll", ServiceAuto.class);
        return q.getResultList();
    }

    public List<ServiceAuto> findByMarca(String marca) {
        TypedQuery<ServiceAuto> q = em.createNamedQuery("ServiceAuto.findByMarca", ServiceAuto.class);
        q.setParameter("marca", marca);
        return q.getResultList();
    }

    public ServiceAuto update(ServiceAuto s) {
        return em.merge(s);
    }

    public void delete(Long id) {
        ServiceAuto s = em.find(ServiceAuto.class, id);
        if (s != null) {
            em.remove(s);
        }
    }
}