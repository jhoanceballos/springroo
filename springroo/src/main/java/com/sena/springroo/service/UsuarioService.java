package com.sena.springroo.service;

import com.sena.springroo.model.Usuario;
import com.sena.springroo.persisten.UsuarioDAO;

import java.util.List;

public class UsuarioService {

    private final UsuarioDAO dao = new UsuarioDAO();

    public List<Usuario> listar(){

        return dao.listar();

    }

    public boolean guardar(Usuario usuario){

        return dao.guardar(usuario);

    }

    public boolean actualizar(Usuario usuario){

        return dao.actualizar(usuario);

    }

    public boolean eliminar(int id){

        return dao.eliminar(id);

    }

    public Usuario buscar(int id){

        return dao.buscar(id);

    }

}