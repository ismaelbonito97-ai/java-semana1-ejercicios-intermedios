/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_ismael;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Ingresa cuántos términos de Fibonacci deseas: ");
            int n = scanner.nextInt();
            
            if (n <= 0) {
                System.out.println("Número inválido.");
            } else {
                int a = 0, b = 1;
                System.out.print("Serie: ");
                for (int i = 0; i < n; i++) {
                    switch (i) {
                        case 0 -> System.out.print(a);
                        case 1 -> System.out.print(", " + b);
                        default -> {
                            int c = a + b;
                            System.out.print(", " + c);
                            a = b;
                            b = c;
                        }
                    }
                }
                System.out.println();
            }
        }
    }
}
