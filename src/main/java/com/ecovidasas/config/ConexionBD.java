package com.ecovidasas.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/ecovidasasdb";

    private static final String USUARIO = "root";

    private static final String CLAVE = "Root1234!";

    public static Connection obtenerConexion() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);

            System.out.println("CONEXION EXITOSA");

        } catch (ClassNotFoundException e) {

            System.out.println("DRIVER NO ENCONTRADO");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("ERROR SQL");
            e.printStackTrace();
        }

        return conexion;
    }
}