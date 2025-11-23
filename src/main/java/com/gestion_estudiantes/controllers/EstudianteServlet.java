package com.gestion_estudiantes.controllers;

import java.io.IOException;
import java.util.List;

import com.gestion_estudiantes.dao.EstudianteDAOImpl;
import com.gestion_estudiantes.models.Estudiante;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/estudiantes")
public class EstudianteServlet extends HttpServlet {
    private EstudianteDAOImpl dao;

    @Override
    public void init() {
        this.dao = new EstudianteDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("/add.jsp").forward(req, resp);
                    break;
                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    Estudiante e = dao.readById(id);
                    req.setAttribute("estudiante", e);
                    req.getRequestDispatcher("/edit.jsp").forward(req, resp);
                    break;
                case "delete":
                    int idDel = Integer.parseInt(req.getParameter("id"));
                    dao.delete(idDel);
                    resp.sendRedirect(req.getContextPath() + "/estudiantes");
                    break;
                default:
                    List<Estudiante> lista = dao.readAll();
                    System.out.println("Tamaño lista: " + lista.size());
                    for (Estudiante es : lista) {
                        System.out.println("Estudiante: " + es.getNombre());
                    }
                    req.setAttribute("lista", lista);
                    req.getRequestDispatcher("/index.jsp").forward(req, resp);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        try {
            if ("create".equals(action)) {
                String nombre = req.getParameter("nombre");
                String correo = req.getParameter("correo");
                String carrera = req.getParameter("carrera");
                Estudiante e = new Estudiante(nombre, correo, carrera);
                dao.create(e);
                resp.sendRedirect(req.getContextPath() + "/estudiantes");
            } else if ("update".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String nombre = req.getParameter("nombre");
                String correo = req.getParameter("correo");
                String carrera = req.getParameter("carrera");
                Estudiante e = new Estudiante(id, nombre, correo, carrera);
                dao.update(e);
                resp.sendRedirect(req.getContextPath() + "/estudiantes");
            } else {
                resp.sendRedirect(req.getContextPath() + "/estudiantes");
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}
