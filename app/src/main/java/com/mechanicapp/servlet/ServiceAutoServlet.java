package com.mechanicapp.servlet;

import java.io.IOException;
import java.util.List;

import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mechanicapp.ejb.ServiceAutoService;
import com.mechanicapp.entity.ServiceAuto;

@WebServlet(name = "ServiceAutoServlet",
        urlPatterns = {"/service", "/service/create", "/service/update", "/service/delete"})
public class ServiceAutoServlet extends HttpServlet {

    @EJB
    private ServiceAutoService serviceAutoService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        switch (path) {
            case "/service/create":
                req.getRequestDispatcher("/service/create.jsp").forward(req, resp);
                break;
            case "/service/update":
                Long id = Long.parseLong(req.getParameter("id"));
                ServiceAuto s = serviceAutoService.findById(id);
                req.setAttribute("service", s);
                req.getRequestDispatcher("/service/update.jsp").forward(req, resp);
                break;
            case "/service/delete":
                Long idDel = Long.parseLong(req.getParameter("id"));
                serviceAutoService.delete(idDel);
                resp.sendRedirect(req.getContextPath() + "/service");
                break;
            default:
                List<ServiceAuto> list = serviceAutoService.findAll();
                req.setAttribute("servicii", list);
                req.getRequestDispatcher("/service/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();

        if ("/service/create".equals(path)) {
            String nume = req.getParameter("numeService");
            String marca = req.getParameter("marca");
            String locatie = req.getParameter("locatie");

            ServiceAuto s = new ServiceAuto(nume, marca, locatie);
            serviceAutoService.create(s);
        } else if ("/service/update".equals(path)) {
            Long id = Long.parseLong(req.getParameter("id"));
            ServiceAuto s = serviceAutoService.findById(id);
            if (s != null) {
                s.setNumeService(req.getParameter("numeService"));
                s.setMarca(req.getParameter("marca"));
                s.setLocatie(req.getParameter("locatie"));
                serviceAutoService.update(s);
            }
        }

        resp.sendRedirect(req.getContextPath() + "/service");
    }
}