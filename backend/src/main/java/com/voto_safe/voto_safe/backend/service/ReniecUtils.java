package com.voto_safe.voto_safe.backend.service;

public class ReniecUtils {


    private static final int[] FACTORES = {3, 2, 7, 6, 5, 4, 3, 2 };
    

    public static boolean validarDNI(String dni,String digitoVerificador) {
        if (dni == null || dni.length() != 8) {
            return false;
        }

        int suma = 0;
        for (int i = 0; i < 8; i++) {
            int digito = Character.getNumericValue(dni.charAt(i));
            suma += digito * FACTORES[i];
        }

        int resto = suma % 11;
        

        
        int digitoVerificadorDNI = Character.getNumericValue(digitoVerificador.charAt(0));

        return resto  == digitoVerificadorDNI; // si el dígito verificador calculado coincide con el dígito verificador del DNI, es válido
    }


}
 