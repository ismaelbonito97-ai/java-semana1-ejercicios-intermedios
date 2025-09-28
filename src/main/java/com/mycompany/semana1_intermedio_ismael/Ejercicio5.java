/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_ismael;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Ingresa un número entero no negativo: ");
            int n = scanner.nextInt();
            long factorial = 1;
            
            if (n < 0) {
                System.out.println("No se puede calcular factorial de un número negativo.");
            } else {
                for (int i = 1; i <= n; i++) {
                    factorial *= i;
                }
                System.out.println(n + "! = " + factorial);
            }
        }
    }
}
