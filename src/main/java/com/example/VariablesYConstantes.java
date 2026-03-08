package com.example;

public class VariablesYConstantes {
    // Declara y asigna variables de diferentes tipos
    public static void demostrarDeclaracionAsignacion() {

        int edad = 18;
        double altura = 1.75;
        char letra = 'A';
        boolean activo = true;
        String nombre = "Juan";

        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
        System.out.println("Letra: " + letra);
        System.out.println("Activo: " + activo);
        System.out.println("Nombre: " + nombre);
    }

    // Ejemplos de nombres en camelCase
    public static void demostrarConvencionesNombres() {

        int numeroDeEstudiantes = 25;
        double promedioFinal = 4.5;
        String nombreCompleto = "Carlos Lopez";
        boolean usuarioActivo = true;

        System.out.println("numeroDeEstudiantes: " + numeroDeEstudiantes);
        System.out.println("promedioFinal: " + promedioFinal);
        System.out.println("nombreCompleto: " + nombreCompleto);
        System.out.println("usuarioActivo: " + usuarioActivo);
    }

    // Uso de constantes con final
    public static void demostrarConstantes() {

        final double PI = 3.1416;
        final int DIAS_SEMANA = 7;
        final String PAIS = "Colombia";

        System.out.println("PI: " + PI);
        System.out.println("DIAS_SEMANA: " + DIAS_SEMANA);
        System.out.println("PAIS: " + PAIS);

        
    }
}
