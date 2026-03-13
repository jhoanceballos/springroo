package com.sena.springroo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sena.springroo.persisten.PersistenAdmin;

@Controller
public class UsuarioController {

    @PostMapping("/guardar")
    public String guardarUsuario(
            @RequestParam String nombre,
            @RequestParam String correo){

        PersistenAdmin pa = new PersistenAdmin();

        pa.sei(nombre, correo);

        return "redirect:/formulario.html";
    }


    @PostMapping("/eliminar")
    public String eliminarUsuario(@RequestParam int id){

        PersistenAdmin pa = new PersistenAdmin();

        pa.dili(id);   // USANDO EL MÉTODO DILI

        return "redirect:/formulario.html";
    }

}
