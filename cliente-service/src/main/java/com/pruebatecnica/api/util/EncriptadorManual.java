package com.pruebatecnica.api.util;

import java.util.Base64;

public class EncriptadorManual {
    public static void main(String[] args) {
        String codigo = "midorima9841";
        String encriptado = Base64.getEncoder().encodeToString(codigo.getBytes());
        System.out.println("Código encriptado: " + encriptado);
    }
}

