package com.example;

import java.util.Scanner;

public class EntradaDeDatos {

    private static final Scanner sc = new Scanner(System.in);

    // leer int, double, String palabra y String linea
    public static void leerVariosTipos() {
        System.out.print("Ingrese un entero: ");
        int numero = sc.nextInt();

        System.out.print("Ingrese un decimal: ");
        double decimal = sc.nextDouble();

        System.out.print("Ingrese una palabra: ");
        String palabra = sc.next();

        sc.nextLine(); // limpiar salto pendiente

        System.out.print("Ingrese una linea completa: ");
        String linea = sc.nextLine();

        System.out.println("Entero: " + numero);
        System.out.println("Decimal: " + decimal);
        System.out.println("Palabra: " + palabra);
        System.out.println("Linea: " + linea);
    }


    // problema del salto de linea pendiente
    public static void manejarSaltoDeLineaPendiente() {
        System.out.print("Ingrese edad: ");
        int edad = sc.nextInt();

        sc.nextLine(); // limpiar buffer

        System.out.print("Ingrese nombre completo: ");
        String nombre = sc.nextLine();

        System.out.println("Edad: " + edad);
        System.out.println("Nombre: " + nombre);
    }
}
