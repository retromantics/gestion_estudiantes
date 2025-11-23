package com.gestion_estudiantes.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {
    private static ConexionBD instancia;
    private Connection conexion;
    // private final String driverDB = "postgresql";
    // private final String puertoDB = "5432";
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_estudiantes?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    private ConexionBD() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }
    
}

