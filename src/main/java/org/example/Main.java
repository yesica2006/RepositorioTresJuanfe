 package org.example;

 import java.sql.SQLOutput;
 import java.util.Scanner;

 public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String rojo="\u001B[31m";
        String amarillo="\u001B[33m";
        String azul="\u001B[34m";
        String purpura="\u001B[35m";
        String negro="\u001B[30m";
        String naranja="\u001B[215m";

        System.out.println(azul+ "*** FABICA DE LICORES DE ANTIOQUIA\uD83C\uDF7B ***");
        System.out.println(amarillo+ "**************************");

        Scanner leerDato = new Scanner(System.in);

        System.out.println(rojo+ "Bienvenido: ");
        System.out.println(purpura+ "ingresa tu usuario \uD83E\uDD29");
        String nombreUsuario=leerDato.nextLine();

        System.out.println(naranja+ "ingresa tu usuario \uD83D\uDD10");
        String contraseñaUsuario=leerDato.nextLine();

        System.out.println("El usuario ingresado fue: "+nombreUsuario);
        System.out.println("La contraseña ingresada fue: "+contraseñaUsuario);

    }
}