package com.example;

public class ConversionDeTipos {
    
     // WIDENING (automático)
    public static void demostrarCastingImplicito() {

        int numeroEntero = 10;
        double numeroDouble = numeroEntero; // conversión implícita

        System.out.println("Entero: " + numeroEntero);
        System.out.println("Convertido a double: " + numeroDouble);
    }


    // NARROWING (manual)
    public static void demostrarCastingExplicito() {

        double numeroDouble = 9.78;
        int numeroEntero = (int) numeroDouble; // casting explícito

        System.out.println("Double: " + numeroDouble);
        System.out.println("Convertido a int: " + numeroEntero);
    }


    // pérdida de precisión
    public static void demostrarProblemasDePrecision() {

        double numeroGrande = 123.456789;

        int numeroConvertido = (int) numeroGrande;

        System.out.println("Original: " + numeroGrande);
        System.out.println("Convertido a int: " + numeroConvertido);

        // pérdida de decimales

        int numero1 = 1000000;
        float numero2 = numero1;

        System.out.println("int grande: " + numero1);
        System.out.println("convertido a float: " + numero2);
    }

}
