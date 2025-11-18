package com.mechanicapp.servlet;

import com.mechanicapp.ejb.ProprietarService;
import com.mechanicapp.ejb.ServiceAutoService; // <-- 1. IMPORTĂ
import com.mechanicapp.ejb.StatusService;
import com.mechanicapp.entity.Proprietar;
import com.mechanicapp.entity.ServiceAuto; // <-- 2. IMPORTĂ
import com.mechanicapp.entity.StatusReparatie;

import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "StatusServlet",
        urlPatterns = {"/status", "/status/create", "/status/update", "/status/delete"})
public class StatusServlet extends HttpServlet {

    @EJB
    private StatusService statusService;

    @EJB
    private ProprietarService proprietarService;

    @EJB
    private ServiceAutoService serviceAutoService; // <-- 3. INJECTEAZĂ AL TREILEA SERVICE

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        switch (path) {
            case "/status/create":
                List<Proprietar> proprietari = proprietarService.findAll();
                req.setAttribute("proprietari", proprietari);
                req.getRequestDispatcher("/status/create.jsp").forward(req, resp);
                break;

            case "/status/update":
                Long id = Long.parseLong(req.getParameter("id"));
                StatusReparatie s = statusService.findById(id);
                req.setAttribute("status", s);
                req.getRequestDispatcher("/status/update.jsp").forward(req, resp);
                break;

            case "/status/delete":
                Long idDel = Long.parseLong(req.getParameter("id"));
                statusService.delete(idDel);
                resp.sendRedirect(req.getContextPath() + "/status");
                break;

            default: // "/status"
                List<StatusReparatie> list = statusService.findAll();
                req.setAttribute("statusuri", list);
                req.getRequestDispatcher("/status/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        if ("/status/create".equals(path)) {
            try {
                // <-- 4. LOGICA DE ORCHESTRARE ÎNCEPE AICI -->

                // Pasul 1: Obține Proprietarul (Tranzacția 1 - PostgreSQL)
                Long idProprietar = Long.parseLong(req.getParameter("idProprietar"));
                Proprietar p = proprietarService.findById(idProprietar);
                if (p == null) {
                    throw new IllegalArgumentException("Proprietar inexistent: " + idProprietar);
                }

                // Pasul 2: Găsește Service-ul (Tranzacția 2 - MSSQL)
                List<ServiceAuto> servicii = serviceAutoService.findByMarca(p.getMarcaMasina());
                if (servicii.isEmpty()) {
                    throw new IllegalStateException("Nu exista service pentru marca: " + p.getMarcaMasina());
                }
                ServiceAuto s = servicii.get(0); // Luăm primul service găsit

                // Pasul 3: Creează Statusul (Tranzacția 3 - Oracle)
                // Apelăm o metodă NOUĂ în StatusService care doar salvează
                statusService.createStatusReparatie(p, s);

                // Gata, redirecționăm
                resp.sendRedirect(req.getContextPath() + "/status");

            } catch (Exception e) {
                // Daca apare o eroare (ex: nu gaseste service), afisam eroarea
                // Si trimitem din nou lista de proprietari
                req.setAttribute("error", e.getMessage());
                List<Proprietar> proprietari = proprietarService.findAll();
                req.setAttribute("proprietari", proprietari);
                req.getRequestDispatcher("/status/create.jsp").forward(req, resp);
            }

        } else if ("/status/update".equals(path)) {
            Long id = Long.parseLong(req.getParameter("id"));
            String statusRep = req.getParameter("statusReparatie");

            StatusReparatie s = statusService.findById(id);
            if (s != null) {
                s.setStatusReparatie(statusRep);
                statusService.update(s);
            }
            resp.sendRedirect(req.getContextPath() + "/status");
        }
    }
}