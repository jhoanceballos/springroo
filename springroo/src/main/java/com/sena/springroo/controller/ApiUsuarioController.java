package com.sena.springroo.controller;

import com.sena.springroo.model.Usuario;
import com.sena.springroo.persisten.PersistenAdmin;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class ApiUsuarioController {

    PersistenAdmin pa = new PersistenAdmin();

    @GetMapping
    public String consultarUsuario(@RequestParam(required=false) String nombre){

        if(nombre == null){
            return "<h2>Debe enviar el nombre</h2>" +
                    "<br>" +
                    "<a href='/formulario.html'>Volver al formulario</a>";
        }

        Usuario u = pa.buscarPorNombre(nombre);

        if(u == null){
            return "<h2>Usuario no encontrado</h2>" +
                    "<br>" +
                    "<a href='/formulario.html'>Volver al formulario</a>";
        }

        return "<h2>Usuario encontrado</h2>" +
                "<p>ID: " + u.getId() + "</p>" +
                "<p>Nombre: " + u.getNombre() + "</p>" +
                "<p>Correo: " + u.getCorreo() + "</p>" +
                "<br>" +
                "<a href='/formulario.html'>Volver al formulario</a>";
    }

    @PostMapping
    public String crearUsuario(@ModelAttribute Usuario usuario){

        pa.sei(usuario);

        return "<h2>Usuario creado correctamente</h2>" +
                "<br>" +
                "<a href='/formulario.html'>Volver al formulario</a>";
    }

    @PutMapping
    public String actualizarUsuario(@ModelAttribute Usuario usuario){

        pa.actualizar(usuario);

        return "<h2>Usuario actualizado correctamente</h2>" +
                "<br>" +
                "<a href='/formulario.html'>Volver al formulario</a>";
    }

    @DeleteMapping
    public String eliminarUsuario(@RequestParam int id){

        pa.dili(id);

        return "<h2>Usuario eliminado correctamente</h2>" +
                "<br>" +
                "<a href='/formulario.html'>Volver al formulario</a>";
    }

}