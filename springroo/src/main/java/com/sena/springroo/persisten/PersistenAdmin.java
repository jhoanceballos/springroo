package com.sena.springroo.persisten;

import com.sena.springroo.model.Usuario;
import java.sql.*;

public class PersistenAdmin {

    public void sei(Usuario u){

        try{

            Connection con = Conexion.getConexion();

            String sql = "INSERT INTO usuario(nombre,correo) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,u.getNombre());
            ps.setString(2,u.getCorreo());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    public void actualizar(Usuario u){

        try{

            Connection con = Conexion.getConexion();

            String sql = "UPDATE usuario SET nombre=?,correo=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,u.getNombre());
            ps.setString(2,u.getCorreo());
            ps.setInt(3,u.getId());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    public void dili(int id){

        try{

            Connection con = Conexion.getConexion();

            String sql = "DELETE FROM usuario WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    public Usuario buscarPorNombre(String nombre){

        Usuario u = null;

        try{

            Connection con = Conexion.getConexion();

            String sql = "SELECT * FROM usuario WHERE nombre=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,nombre);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                u = new Usuario();

                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));

            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return u;
    }

    public void sei(String nombre, String correo) {
    }
}