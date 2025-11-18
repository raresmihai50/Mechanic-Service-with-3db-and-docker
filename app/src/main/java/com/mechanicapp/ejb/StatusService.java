package com.mechanicapp.ejb;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import com.mechanicapp.entity.Proprietar;
import com.mechanicapp.entity.ServiceAuto;
import com.mechanicapp.entity.StatusReparatie;

@Stateless
public class StatusService {

    @PersistenceContext(unitName = "OracleDS")
    private EntityManager em;

    // <-- 2. ȘTERGEM INJECȚIILE EJB. NU MAI SUNT NECESARE AICI. -->
    // @EJB
    // private ProprietarService proprietarService;
    // @EJB
    // private ServiceAutoService serviceAutoService;

    public StatusReparatie create(StatusReparatie s) {
        em.persist(s);
        em.flush();
        return s;
    }

    public StatusReparatie findById(Long id) {
        return em.find(StatusReparatie.class, id);
    }

    public List<StatusReparatie> findAll() {
        TypedQuery<StatusReparatie> q =
                em.createNamedQuery("StatusReparatie.findAll", StatusReparatie.class);
        return q.getResultList();
    }

    public StatusReparatie update(StatusReparatie s) {
        return em.merge(s);
    }

    public void delete(Long id) {
        StatusReparatie s = em.find(StatusReparatie.class, id);
        if (s != null) {
            em.remove(s);
        }
    }

    // <-- 3. ȘTERGEM METODA VECHE ȘI PROBLEMATICĂ -->
    /*
    public StatusReparatie programeazaLaService(Long idProprietar) {
        Proprietar p = proprietarService.findById(idProprietar);
        // ... etc
        // ACEASTA METODA CAUZA EROAREA JTA
    }
    */

    // <-- 4. ADĂUGĂM METODA NOUĂ, SIMPLĂ -->
    /**
     * Această metodă rulează în propria sa tranzacție (pe Oracle).
     * Ea doar primește datele pre-calculate din Servlet și le persistă.
     */
    public StatusReparatie createStatusReparatie(Proprietar p, ServiceAuto s) {
        StatusReparatie status = new StatusReparatie();

        // Date de la Proprietar
        status.setIdProprietar(p.getId());
        status.setNumeMasina(p.getNumeMasina());
        status.setMarcaMasina(p.getMarcaMasina());
        status.setKilometrii(p.getKilometriiMasina());

        // Date de la Service
        status.setIdServiceAuto(s.getId());
        status.setNumeService(s.getNumeService());
        status.setLocatieService(s.getLocatie());

        // Statusul și data sunt setate automat de constructorul entității
        
        em.persist(status);
        em.flush();
        return status;
    }
}