package com.example;

public class TiposDeDatosPrimitivos {
    // byte, short, int, long
    public static void demostrarEnteros() {

        byte numeroByte = 100;
        short numeroShort = 20000;
        int numeroInt = 1000000;
        long numeroLong = 10000000000L;

        System.out.println("byte: " + numeroByte);
        System.out.println("short: " + numeroShort);
        System.out.println("int: " + numeroInt);
        System.out.println("long: " + numeroLong);

        System.out.println("Rango byte: " + Byte.MIN_VALUE + " a " + Byte.MAX_VALUE);
        System.out.println("Rango short: " + Short.MIN_VALUE + " a " + Short.MAX_VALUE);
        System.out.println("Rango int: " + Integer.MIN_VALUE + " a " + Integer.MAX_VALUE);
        System.out.println("Rango long: " + Long.MIN_VALUE + " a " + Long.MAX_VALUE);
    }

    // float y double
    public static void demostrarFlotantes() {

        float numeroFloat = 5.5f;
        double numeroDouble = 10.123456789;

        System.out.println("float: " + numeroFloat);
        System.out.println("double: " + numeroDouble);
    }

    // char
    public static void demostrarCaracteres() {

        char letra = 'A';
        char simbolo = '#';
        char numero = '5';

        System.out.println("letra: " + letra);
        System.out.println("simbolo: " + simbolo);
        System.out.println("numero: " + numero);
    }

    // boolean
    public static void demostrarBooleanos() {

        boolean verdadero = true;
        boolean falso = false;

        System.out.println("verdadero: " + verdadero);
        System.out.println("falso: " + falso);
    }

    // valores por defecto (solo se ven en variables de instancia)
    static int enteroPorDefecto;
    static double doublePorDefecto;
    static boolean booleanPorDefecto;
    static char charPorDefecto;

    public static void demostrarValoresPorDefecto() {

        System.out.println("int por defecto: " + enteroPorDefecto);
        System.out.println("double por defecto: " + doublePorDefecto);
        System.out.println("boolean por defecto: " + booleanPorDefecto);
        System.out.println("char por defecto: " + charPorDefecto);
    }
}
