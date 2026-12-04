
package com.mycompany.tema6;

import java.util.Scanner;

public class Palindromo {

    public static boolean esPalindromo(String texto) {

        texto = texto.toLowerCase().replace(" ", "");

        String textoInvertido = new StringBuilder(texto).reverse().toString();

        return texto.equals(textoInvertido);
    }

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingresa una palabra o frase: ");
            String texto = entrada.nextLine();
            
            if (esPalindromo(texto)) {
                System.out.println("Es un palindromo");
            } else {
                System.out.println("No es palindromo");
            }
        }
    }
}

