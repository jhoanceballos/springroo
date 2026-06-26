package com.sena.springroo.persisten;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/springroo";
    private static final String USER = "root";
    private static final String PASSWORD = "clave_secreta_root";

    public static Connection getConexion() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {

            throw new RuntimeException("Error al conectar con la base de datos", e);

        }

    }

}