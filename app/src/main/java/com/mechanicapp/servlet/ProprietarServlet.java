package com.mechanicapp.servlet;

import java.io.IOException;
import java.util.List;

import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mechanicapp.ejb.ProprietarService;
import com.mechanicapp.entity.Proprietar;

@WebServlet(name = "ProprietarServlet",
        urlPatterns = {"/proprietari", "/proprietari/create", "/proprietari/update", "/proprietari/delete"})
public class ProprietarServlet extends HttpServlet {

    @EJB
    private ProprietarService proprietarService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        switch (path) {
            case "/proprietari/create":
                req.getRequestDispatcher("/proprietari/create.jsp").forward(req, resp);
                break;
            case "/proprietari/update":
                Long id = Long.parseLong(req.getParameter("id"));
                Proprietar p = proprietarService.findById(id);
                req.setAttribute("proprietar", p);
                req.getRequestDispatcher("/proprietari/update.jsp").forward(req, resp);
                break;
            case "/proprietari/delete":
                Long idDel = Long.parseLong(req.getParameter("id"));
                proprietarService.delete(idDel);
                resp.sendRedirect(req.getContextPath() + "/proprietari");
                break;
            default:
                List<Proprietar> list = proprietarService.findAll();
                req.setAttribute("proprietari", list);
                req.getRequestDispatcher("/proprietari/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        if ("/proprietari/create".equals(path)) {
            String marca = req.getParameter("marcaMasina");
            String nume = req.getParameter("numeMasina");
            Integer km = Integer.parseInt(req.getParameter("kilometriiMasina"));

            Proprietar p = new Proprietar(marca, nume, km);
            proprietarService.create(p);
        } else if ("/proprietari/update".equals(path)) {
            Long id = Long.parseLong(req.getParameter("id"));
            Proprietar p = proprietarService.findById(id);
            if (p != null) {
                p.setMarcaMasina(req.getParameter("marcaMasina"));
                p.setNumeMasina(req.getParameter("numeMasina"));
                p.setKilometriiMasina(Integer.parseInt(req.getParameter("kilometriiMasina")));
                proprietarService.update(p);
            }
        }

        resp.sendRedirect(req.getContextPath() + "/proprietari");
    }
}