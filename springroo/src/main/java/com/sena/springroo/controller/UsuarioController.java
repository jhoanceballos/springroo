package com.sena.springroo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.sena.springroo.persisten.PersistenAdmin;

@Controller
public class UsuarioController {
    private static final Logger log =
            LoggerFactory.getLogger(
                    UsuarioController.class);
    @PostMapping("/guardar")
    public String guardarUsuario(
            @RequestParam String nombre,
            @RequestParam String correo){

        PersistenAdmin pa = new PersistenAdmin();

        log.info("Guardando usuario: {}", nombre);

        pa.sei(nombre, correo);

        log.info("Usuario guardado correctamente");

        return "redirect:/formulario.html";
    }


    @PostMapping("/eliminar")
    public String eliminarUsuario(@RequestParam int id){

        PersistenAdmin pa = new PersistenAdmin();

        pa.dili(id);   // USANDO EL MÉTODO DILI

        return "redirect:/formulario.html";
    }

}
