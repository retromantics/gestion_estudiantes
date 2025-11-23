package com.gestion_estudiantes.dao;

import java.util.List;

import com.gestion_estudiantes.models.Estudiante;

public interface EstudianteDAO {
    void create(Estudiante e);
    List<Estudiante> readAll();
    Estudiante readById(int id);
    void update(Estudiante e);
    void delete(int id);
}
