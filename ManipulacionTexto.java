
package com.mycompany.tema6;

import java.util.Scanner;

public class ManipulacionTexto {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.println("Ingresa un texto largo:");
            String texto = entrada.nextLine();
            
            String textoMinusculas = texto.toLowerCase();
            
            String palabra = "ingeniería";
            
            int contador = 0;
            int posicion = 0;
            
            while ((posicion = textoMinusculas.indexOf(palabra, posicion)) != -1) {
                contador++;
                posicion = posicion + palabra.length();
            }
            
            System.out.println("La palabra ingenieria aparece "
                    + contador + " veces.");
        }
    }
}
