package com.example;

public class Operadores {
    // + - * / %
    public static void demostrarAritmeticos() {

        int a = 10;
        int b = 3;

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicacion: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulo: " + (a % b));
    }


    // ++ --
    public static void demostrarIncrementoDecremento() {

        int x = 5;

        System.out.println("Valor inicial: " + x);

        System.out.println("Post incremento: " + (x++));
        System.out.println("Despues del post incremento: " + x);

        System.out.println("Pre incremento: " + (++x));

        System.out.println("Post decremento: " + (x--));
        System.out.println("Pre decremento: " + (--x));
    }


    // > >= < <= == !=
    public static void demostrarRelacionales() {

        int a = 10;
        int b = 20;

        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
    }


    // && || !
    public static void demostrarLogicos() {

        boolean x = true;
        boolean y = false;

        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));
        System.out.println("!y: " + (!y));
    }


    // += -= *= /= %=
    public static void demostrarAsignacionCompuesta() {

        int numero = 10;

        numero += 5;
        System.out.println("+= : " + numero);

        numero -= 3;
        System.out.println("-= : " + numero);

        numero *= 2;
        System.out.println("*= : " + numero);

        numero /= 4;
        System.out.println("/= : " + numero);

        numero %= 3;
        System.out.println("%= : " + numero);
    }


    // condicion ? valor1 : valor2
    public static void demostrarOperadorTernario() {

        int edad = 18;

        String resultado = (edad >= 18) ? "Mayor de edad" : "Menor de edad";

        System.out.println(resultado);
    }
}
