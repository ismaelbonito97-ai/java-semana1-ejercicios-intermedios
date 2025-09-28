/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_ismael;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double saldo = 1000.0;
            int opcion;
            
            do {
                System.out.println("\n=== CAJERO AUTOMÁTICO ===");
                System.out.println("1. Consultar saldo");
                System.out.println("2. Depositar dinero");
                System.out.println("3. Retirar dinero");
                System.out.println("4. Salir");
                System.out.print("Elige una opción: ");
                opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1 -> System.out.println("Tu saldo actual es: $" + saldo);
                    case 2 -> {
                        System.out.print("Ingresa el monto a depositar: $");
                        double deposito = scanner.nextDouble();
                        if (deposito > 0) {
                            saldo += deposito;
                            System.out.println("Depósito exitoso.");
                        } else {
                            System.out.println("Monto inválido.");
                        }
                    }
                    case 3 -> {
                        System.out.print("Ingresa el monto a retirar: $");
                        double retiro = scanner.nextDouble();
                        if (retiro > 0 && retiro <= saldo) {
                            saldo -= retiro;
                            System.out.println("Retiro exitoso.");
                        } else {
                            System.out.println("Monto inválido o saldo insuficiente.");
                        }
                    }
                    case 4 -> System.out.println("Gracias por usar el cajero.");
                    default -> System.out.println("Opción no válida.");
                }
            } while (opcion != 4);
        }
    }
}
