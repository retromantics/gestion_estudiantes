package com.gestion_estudiantes.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gestion_estudiantes.models.Estudiante;
import com.gestion_estudiantes.utils.ConexionBD;

public class EstudianteDAOImpl implements EstudianteDAO {

    private Connection conn;

    public EstudianteDAOImpl() {
        conn = ConexionBD.getInstancia().getConexion();
    }

    @Override
    public void create(Estudiante e) {
        String sql = "INSERT INTO estudiantes(nombre, correo, carrera) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            {
                ps.setString(1, e.getNombre());
                ps.setString(2, e.getCorreo());
                ps.setString(3, e.getCarrera());
                ps.executeUpdate();
                ps.close();
            }
        } catch (SQLException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
    }

    //@Override
    // public List<Estudiante> readAll_() {
    //     List<Estudiante> lista = new ArrayList<>();

    //     try {
    //         String sql = "SELECT * FROM estudiantes ORDER BY id";
    //         PreparedStatement ps = conn.prepareStatement(sql);
    //         ResultSet rs = ps.executeQuery();
    //         while (rs.next()) {
    //             Estudiante e = new Estudiante(
    //                     rs.getInt("id"),
    //                     rs.getString("nombre"),
    //                     rs.getString("correo"),
    //                     rs.getString("carrera")
    //             );
    //             lista.add(e);
    //         }
    //         rs.close();
    //         ps.close();
    //     } catch (SQLException e) {
    //         e.printStackTrace();
    //     }
    //     return lista;
    // }

    @Override
    public Estudiante readById(int id) {
        Estudiante estudiante = null;

        try {
            String sql = "SELECT * FROM estudiantes WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                estudiante = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("carrera")
                );
            }
            rs.close();
            ps.close();
            return estudiante;
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void update(Estudiante e) {

        try {

            String sql = "UPDATE estudiantes SET nombre = ?, correo = ?, carrera = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getCorreo());
            ps.setString(3, e.getCarrera());
            ps.setInt(4, e.getId());
            ps.executeUpdate();
            ps.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
    @Override
public List<Estudiante> readAll() {
    System.out.println("→ Entrando a readAll()");

    List<Estudiante> lista = new ArrayList<>();

    try {
        
        System.out.println("→ Conexión obtenida: " + conn);

        PreparedStatement ps = conn.prepareStatement("SELECT * FROM estudiantes");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("→ Leyendo registro: " + rs.getString("nombre"));
            lista.add(new Estudiante(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("correo"),
                rs.getString("carrera")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}


}

