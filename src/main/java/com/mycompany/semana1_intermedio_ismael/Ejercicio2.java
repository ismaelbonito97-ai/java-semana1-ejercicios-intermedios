/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_ismael;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcion;
            
            do {
                System.out.println("\n=== CALCULADORA AVANZADA ===");
                System.out.println("1. Suma");
                System.out.println("2. Resta");
                System.out.println("3. Multiplicación");
                System.out.println("4. División");
                System.out.println("5. Potencia (x^y)");
                System.out.println("6. Raíz cuadrada");
                System.out.println("7. Salir");
                System.out.print("Elige una operación: ");
                opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Ingresa el primer número: ");
                        double a1 = scanner.nextDouble();
                        System.out.print("Ingresa el segundo número: ");
                        double b1 = scanner.nextDouble();
                        System.out.println("Resultado: " + (a1 + b1));
                    }
                    case 2 -> {
                        System.out.print("Ingresa el primer número: ");
                        double a2 = scanner.nextDouble();
                        System.out.print("Ingresa el segundo número: ");
                        double b2 = scanner.nextDouble();
                        System.out.println("Resultado: " + (a2 - b2));
                    }
                    case 3 -> {
                        System.out.print("Ingresa el primer número: ");
                        double a3 = scanner.nextDouble();
                        System.out.print("Ingresa el segundo número: ");
                        double b3 = scanner.nextDouble();
                        System.out.println("Resultado: " + (a3 * b3));
                    }
                    case 4 -> {
                        System.out.print("Ingresa el dividendo: ");
                        double a4 = scanner.nextDouble();
                        System.out.print("Ingresa el divisor: ");
                        double b4 = scanner.nextDouble();
                        if (b4 != 0) {
                            System.out.println("Resultado: " + (a4 / b4));
                        } else {
                            System.out.println("Error: División por cero.");
                        }
                    }
                    case 5 -> {
                        System.out.print("Ingresa la base: ");
                        double base = scanner.nextDouble();
                        System.out.print("Ingresa el exponente: ");
                        double exp = scanner.nextDouble();
                        System.out.println("Resultado: " + Math.pow(base, exp));
                    }
                    case 6 -> {
                        System.out.print("Ingresa un número: ");
                        double num = scanner.nextDouble();
                        if (num >= 0) {
                            System.out.println("Resultado: " + Math.sqrt(num));
                        } else {
                            System.out.println("Error: Raíz de número negativo.");
                        }
                    }
                    case 7 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción no válida.");
                }
            } while (opcion != 7);
        }
    }
}
