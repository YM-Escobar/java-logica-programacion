package com.example;

public class ManipulacionCadenas {
    // + y concat()
    public static void demostrarConcatenacion() {

        String nombre = "Juan";
        String apellido = "Perez";

        String completo1 = nombre + " " + apellido;

        String completo2 = nombre.concat(" ").concat(apellido);

        System.out.println("Con + : " + completo1);
        System.out.println("Con concat: " + completo2);
    }

    // metodos de String
    public static void demostrarMetodosUtiles() {

        String texto = " Hola Mundo ";

        System.out.println("length: " + texto.length());

        System.out.println("charAt: " + texto.charAt(1));

        System.out.println("substring: " + texto.substring(1, 5));

        System.out.println("toUpperCase: " + texto.toUpperCase());

        System.out.println("toLowerCase: " + texto.toLowerCase());

        System.out.println("trim: " + texto.trim());

        System.out.println("equals: " + texto.equals("Hola"));

        System.out.println("equalsIgnoreCase: " + texto.equalsIgnoreCase(" hola mundo "));

        System.out.println("contains: " + texto.contains("Mun"));

        System.out.println("startsWith: " + texto.trim().startsWith("Hola"));

        System.out.println("endsWith: " + texto.trim().endsWith("Mundo"));
    }

    // inmutabilidad
    public static void demostrarInmutabilidad() {

        String texto = "Hola";

        texto.concat(" Mundo");

        System.out.println("Sin guardar: " + texto);

        texto = texto.concat(" Mundo");

        System.out.println("Guardando: " + texto);
    }

    // StringBuilder
    public static void usarStringBuilder() {

        StringBuilder sb = new StringBuilder();

        sb.append("Hola");
        sb.append(" ");
        sb.append("Mundo");

        System.out.println(sb.toString());
    }
}
