package com.pruebatecnica.api.util;
import java.util.Base64;

public class EncryptionUtil {
	
	    public static String desencriptar(String codigoEncriptado) {
	        return new String(Base64.getDecoder().decode(codigoEncriptado));
	    }

	    public static String encriptar(String codigo) {
	        return Base64.getEncoder().encodeToString(codigo.getBytes());
	    }
	

}
