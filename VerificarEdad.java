
package com.mycompany.tema6;

import java.util.Scanner;

public class VerificarEdad {

    public static boolean puedeVotar(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingresa tu edad: ");
            int edad = entrada.nextInt();
            
            if (edad >= 0) {
                
                if (puedeVotar(edad)) {
                    System.out.println("Puedes votar.");
                } else {
                    System.out.println("No puedes votar, eres menor de edad.");
                }
                
            } else {
                System.out.println("La edad no puede ser negativa.");
            }
        }
    }
}

