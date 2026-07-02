package com.sena.springroo.persisten;

import com.sena.springroo.model.Usuario;
import com.sena.springroo.util.Encriptador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // INSERTAR
    public boolean guardar(Usuario usuario){

        String sql="INSERT INTO usuario(nombre,correo,clave) VALUES(?,?,?)";

        try(Connection con=Conexion.getConexion();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,usuario.getNombre());
            ps.setString(2,usuario.getCorreo());
            ps.setString(3, Encriptador.encriptar(usuario.getClave()));

            return ps.executeUpdate()>0;

        }catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }

    // LISTAR
    public List<Usuario> listar(){

        List<Usuario> lista=new ArrayList<>();

        String sql="SELECT * FROM usuario ORDER BY id";

        try(Connection con=Conexion.getConexion();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){

            while(rs.next()){

                Usuario u=new Usuario();

                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setClave(rs.getString("clave"));

                lista.add(u);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return lista;

    }

    // BUSCAR POR ID
    public Usuario buscar(int id){

        String sql="SELECT * FROM usuario WHERE id=?";

        try(Connection con=Conexion.getConexion();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Usuario u=new Usuario();

                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setClave(rs.getString("clave"));

                return u;

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return null;

    }

    // ACTUALIZAR
    public boolean actualizar(Usuario usuario){

        String sql="UPDATE usuario SET nombre=?,correo=?,clave=? WHERE id=?";

        try(Connection con=Conexion.getConexion();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,usuario.getNombre());
            ps.setString(2,usuario.getCorreo());
            ps.setString(3, Encriptador.encriptar(usuario.getClave()));
            ps.setInt(4,usuario.getId());

            return ps.executeUpdate()>0;

        }catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }

    // ELIMINAR
    public boolean eliminar(int id){

        String sql="DELETE FROM usuario WHERE id=?";

        try(Connection con=Conexion.getConexion();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            return ps.executeUpdate()>0;

        }catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }

}