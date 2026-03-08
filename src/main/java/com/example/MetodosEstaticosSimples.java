package com.example;

public class MetodosEstaticosSimples {
    // método simple sin parámetros ni retorno
    public static void ejemploDeclaracionLlamada() {

        saludar();
    }

    public static void saludar() {
        System.out.println("Hola desde un metodo estatico");
    }

    // método con parámetros
    public static void ejemploPasoParametros() {

        mostrarNombre("Carlos");
        sumar(5, 3);
    }

    public static void mostrarNombre(String nombre) {
        System.out.println("Nombre: " + nombre);
    }

    public static void sumar(int a, int b) {
        int resultado = a + b;
        System.out.println("Suma: " + resultado);
    }

    // método con retorno
    public static void ejemploRetornoValores() {

        int resultado = multiplicar(4, 5);
        System.out.println("Resultado: " + resultado);
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    // sobrecarga de métodos
    public static void ejemploSobrecarga() {

        System.out.println("Suma int: " + sumarSobrecarga(2, 3));
        System.out.println("Suma double: " + sumarSobrecarga(2.5, 3.5));
    }

    public static int sumarSobrecarga(int a, int b) {
        return a + b;
    }

    public static double sumarSobrecarga(double a, double b) {
        return a + b;
    }
}
