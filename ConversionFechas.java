
package com.mycompany.tema6;

import java.time.LocalDate;
import java.util.Scanner;

public class ConversionFechas {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingresa una fecha (YYYY-MM-DD): ");
            String fechaTexto = entrada.nextLine();
            
            LocalDate fecha = LocalDate.parse(fechaTexto);
            
            LocalDate semanaDespues = fecha.plusWeeks(1);
            LocalDate mesAntes = fecha.minusMonths(1);
            
            System.out.println("Fecha ingresada: " + fecha);
            System.out.println("Una semana despues: " + semanaDespues);
            System.out.println("Un mes antes: " + mesAntes);
        }
    }
}
