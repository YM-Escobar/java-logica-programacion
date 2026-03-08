package com.example;

public class EstructurasCondicionales {
    // if simple
    public static void ejemploIf() {

        int edad = 20;

        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        }
    }

    // if - else
    public static void ejemploIfElse() {

        int numero = 5;

        if (numero % 2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
        }
    }

    // if - else if - else
    public static void ejemploIfElseIfElse() {

        int nota = 4;

        if (nota >= 9) {
            System.out.println("Excelente");
        } else if (nota >= 7) {
            System.out.println("Bueno");
        } else if (nota >= 5) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }

    // switch tradicional
    public static void ejemploSwitch() {

        int dia = 3;

        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;

            case 2:
                System.out.println("Martes");
                break;

            case 3:
                System.out.println("Miercoles");
                break;

            case 4:
                System.out.println("Jueves");
                break;

            default:
                System.out.println("Otro dia");
        }
    }

    // switch expression (Java 14+)
    public static void ejemploSwitchExpression() {

        int dia = 2;

        String nombreDia = switch (dia) {
            case 1 -> "Lunes";
            case 2 -> "Martes";
            case 3 -> "Miercoles";
            default -> "Otro dia";
        };

        System.out.println(nombreDia);
    }
}
