package com.sena.springroo.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

//Controller
public class ErrorControlador {

    @RequestMapping("/error")
    public String manejarError(
            HttpServletRequest request,
            Model model) {

        Object status =
                request.getAttribute(
                        RequestDispatcher.ERROR_STATUS_CODE);

        model.addAttribute("status", status);

        return "error";
    }
}