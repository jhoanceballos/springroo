package com.sena.springroo.persisten;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion(){

        Connection con = null;

        try{

            String url = "jdbc:mysql://localhost:3306/springroo";
            String user = "root";
            String pass = "";

            con = DriverManager.getConnection(url,user,pass);

        }catch(Exception e){
            e.printStackTrace();
        }

        return con;
    }

}