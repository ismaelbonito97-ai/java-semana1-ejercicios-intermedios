/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_ismael;


import java.util.Random;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Random random = new Random();
        try (Scanner scanner = new Scanner(System.in)) {
            int numeroSecreto = random.nextInt(100) + 1;
            int intentos = 0;
            int intento;
            
            System.out.println("Adivina un número entre 1 y 100.");
            
            do {
                System.out.print("Tu intento: ");
                intento = scanner.nextInt();
                intentos++;
                
                if (intento > numeroSecreto) {
                    System.out.println("Demasiado alto.");
                } else if (intento < numeroSecreto) {
                    System.out.println("Demasiado bajo.");
                } else {
                    System.out.println("¡Felicidades! Lo lograste en " + intentos + " intentos.");
                }
            } while (intento != numeroSecreto);
        }
    }
}
