package com.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ManejoBasicoExcepciones {
    private static final Scanner sc = new Scanner(System.in);

    // division con try catch
    public static void ejemploTryCatchDivision() {

        try {

            int a = 10;
            int b = 0;

            int resultado = a / b;

            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {

            System.out.println("Error: division por cero");

        }

    }

    // error al leer datos
    public static void ejemploTryCatchInput() {

        try {

            System.out.print("Ingrese un numero: ");
            int numero = sc.nextInt();

            System.out.println("Numero: " + numero);

        } catch (InputMismatchException e) {

            System.out.println("Error: debe ingresar un entero");

            sc.nextLine(); // limpiar buffer
        }

    }

    // finally
    public static void ejemploBloqueFinally() {

        try {

        } catch (ArithmeticException e) {

            System.out.println("Ocurrio un error");

        } finally {

            System.out.println("Bloque finally ejecutado");

        }

    }

    // evitar que el programa falle
    public static void evitarCierrePrograma() {

        System.out.print("Ingrese un numero entero: ");

        try {

            int numero = sc.nextInt();

            System.out.println("Numero ingresado: " + numero);

        } catch (InputMismatchException e) {

            System.out.println("Entrada invalida, el programa continua");

            sc.nextLine();
        }

        System.out.println("El programa sigue ejecutandose");

    }
}
