package com.example;

public class ArreglosUnidimensionales {
    // declarar, crear, inicializar
    public static void declararCrearInicializar() {

        int[] numeros1; // declarar

        numeros1 = new int[3]; // crear
        numeros1[0] = 10;
        numeros1[1] = 20;
        numeros1[2] = 30;

        int[] numeros2 = { 1, 2, 3, 4, 5 }; // inicializar directo

        System.out.println("numeros1[0]: " + numeros1[0]);
        System.out.println("numeros2[2]: " + numeros2[2]);
    }

    // length
    public static void mostrarLongitud() {

        int[] arreglo = { 5, 10, 15, 20 };

        System.out.println("Longitud: " + arreglo.length);
    }

    // for clásico
    public static void recorrerConForClasico() {

        int[] arreglo = { 1, 2, 3, 4, 5 };

        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("Indice " + i + ": " + arreglo[i]);
        }
    }

    // for each
    public static void recorrerConForEach() {

        int[] arreglo = { 10, 20, 30, 40 };

        for (int numero : arreglo) {
            System.out.println("Valor: " + numero);
        }
    }

    // array como parámetro y retorno
    public static void arrayComoParametroYRetorno() {

        int[] datos = { 2, 4, 6 };

        imprimirArray(datos);

        int[] nuevo = crearArray();

        imprimirArray(nuevo);
    }

    public static void imprimirArray(int[] arr) {

        for (int n : arr) {
            System.out.println("Elemento: " + n);
        }
    }

    public static int[] crearArray() {

        int[] arr = { 7, 8, 9 };

        return arr;
    }

}
