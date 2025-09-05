package com.pruebatecnica.api.util;

import java.util.Base64;
//clase usada para la encriptacion desde postam,
//cuando se crea un usuario el id se encriptara por eso use STRING
public class Base64Util {

    // Encripta un texto usando Base64
    public static String encrypt(String input) {
        return Base64.getEncoder().encodeToString(input.getBytes());
    }

    // Desencripta un texto Base64
    public static String decrypt(String encoded) {
        return new String(Base64.getDecoder().decode(encoded));
    }
}
