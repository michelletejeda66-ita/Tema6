
package com.mycompany.tema6;

import java.util.Scanner;

public class ConvertirNombres {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            String nombre;
            
            do {
                
                System.out.print("Ingresa un nombre completo (o salir): ");
                nombre = entrada.nextLine();
                
                if (!nombre.equalsIgnoreCase("salir")) {
                    
                    String nombreMayusculas = nombre.toUpperCase();
                    
                    System.out.println("Nombre en mayusculas: "
                            + nombreMayusculas);
                }
                
            } while (!nombre.equalsIgnoreCase("salir"));
            
            System.out.println("Programa finalizado.");
        }
    }
}
