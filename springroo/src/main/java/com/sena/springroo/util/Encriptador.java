package com.sena.springroo.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Encriptador {

    private static final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    // Encriptar contraseña
    public static String encriptar(String clave) {
        return encoder.encode(clave);
    }

    // Verificar contraseña
    public static boolean verificar(String clave, String hash) {
        return encoder.matches(clave, hash);
    }

}