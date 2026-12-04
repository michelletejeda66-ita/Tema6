
package com.mycompany.tema6;

import java.util.Scanner;

public class AreaPerimetroCirculo {

    public static double calcularArea(double radio) {
        return Math.PI * radio * radio;
    }

    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.print("Ingresa el radio del circulo: ");
            double radio = entrada.nextDouble();
            
            if (radio > 0) {
                
                double area = calcularArea(radio);
                double perimetro = calcularPerimetro(radio);
                
                System.out.println("Area del circulo: " + area);
                System.out.println("Perimetro del circulo: " + perimetro);
                
            } else {
                System.out.println("El radio debe ser mayor que cero.");
            }
        }
    }
}

