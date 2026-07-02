package com.sena.springroo.controller;

import com.sena.springroo.model.Usuario;
import com.sena.springroo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UsuarioController {

    private final UsuarioService service = new UsuarioService();

    // Página principal
    @GetMapping("/")
    public String inicio(Model model){

        model.addAttribute("usuarios", service.listar());

        return "index";
    }

    // Guardar usuario
    @PostMapping("/guardar")
    public String guardar(

            @RequestParam String nombre,
            @RequestParam String correo,
            @RequestParam String clave){

        Usuario usuario = new Usuario();

        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        usuario.setClave(clave);

        service.guardar(usuario);

        return "redirect:/";
    }

    // Eliminar usuario
    @GetMapping("/eliminar")
    public String eliminar(@RequestParam int id){

        service.eliminar(id);

        return "redirect:/";
    }

    // Mostrar formulario de edición
    @GetMapping("/editar")
    public String editar(

            @RequestParam int id,
            Model model){

        model.addAttribute(
                "usuario",
                service.buscar(id));

        return "editar";
    }

    // Guardar edición
    @PostMapping("/actualizar")
    public String actualizar(

            @ModelAttribute Usuario usuario){

        service.actualizar(usuario);

        return "redirect:/";
    }

}