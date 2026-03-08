package com.example;

public class ArreglosBidimensionales {
    // declarar y crear matriz
    public static void declararCrearMatrices() {

        int[][] matriz = new int[2][3];

        matriz[0][0] = 1;
        matriz[0][1] = 2;
        matriz[0][2] = 3;

        matriz[1][0] = 4;
        matriz[1][1] = 5;
        matriz[1][2] = 6;

        System.out.println("Valor en [1][2]: " + matriz[1][2]);
    }

    // recorrer matriz
    public static void recorrerMatriz() {

        int[][] matriz = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        for (int i = 0; i < matriz.length; i++) {

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.println(
                        "i=" + i +
                                " j=" + j +
                                " valor=" + matriz[i][j]);

            }

        }
    }

    // ejemplo uso típico
    public static void ejemploUsosTipicos() {

        int[][] tabla = new int[3][3];

        for (int i = 0; i < tabla.length; i++) {

            for (int j = 0; j < tabla[i].length; j++) {

                tabla[i][j] = i + j;

            }

        }

        for (int i = 0; i < tabla.length; i++) {

            for (int j = 0; j < tabla[i].length; j++) {

                System.out.print(tabla[i][j] + " ");

            }

            System.out.println();
        }
    }

}
