/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_ismael;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("¿Cuántos estudiantes hay? ");
            int n = scanner.nextInt();
            
            if (n <= 0) {
                System.out.println("Número inválido.");
                return;
            }
            
            double suma = 0;
            double max = Double.NEGATIVE_INFINITY;
            double min = Double.POSITIVE_INFINITY;
            
            for (int i = 0; i < n; i++) {
                System.out.print("Ingresa la nota del estudiante " + (i + 1) + ": ");
                double nota = scanner.nextDouble();
                suma += nota;
                if (nota > max) max = nota;
                if (nota < min) min = nota;
            }
            
            double promedio = suma / n;
            System.out.printf("Promedio: %.2f\n", promedio);
            System.out.println("Nota más alta: " + max);
            System.out.println("Nota más baja: " + min);
        }
    }
}
