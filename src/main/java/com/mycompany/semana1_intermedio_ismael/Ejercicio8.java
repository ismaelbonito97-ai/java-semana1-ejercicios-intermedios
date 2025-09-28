/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_ismael;

import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

public class Ejercicio8 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ArrayList<Producto> inventario = new ArrayList<>();
            int opcion;
            
            do {
                System.out.println("\n=== SISTEMA DE INVENTARIO ===");
                System.out.println("1. Registrar producto");
                System.out.println("2. Mostrar productos");
                System.out.println("3. Calcular valor total del inventario");
                System.out.println("4. Salir");
                System.out.print("Elige una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir salto de línea
                
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Nombre del producto: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Precio: $");
                        double precio = scanner.nextDouble();
                        System.out.print("Cantidad: ");
                        int cantidad = scanner.nextInt();
                        inventario.add(new Producto(nombre, precio, cantidad));
                        System.out.println("Producto registrado.");
                    }
                    case 2 -> {
                        if (inventario.isEmpty()) {
                            System.out.println("No hay productos registrados.");
                        } else {
                            System.out.println("Productos:");
                            for (Producto p : inventario) {
                                System.out.println("- " + p.nombre + " | $" + p.precio + " | Cantidad: " + p.cantidad);
                            }
                        }
                    }
                    case 3 -> {
                        double total = 0;
                        for (Producto p : inventario) {
                            total += p.precio * p.cantidad;
                        }
                        System.out.println("Valor total del inventario: $" + total);
                    }
                    case 4 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción no válida.");
                }
            } while (opcion != 4);
        }
    }
}