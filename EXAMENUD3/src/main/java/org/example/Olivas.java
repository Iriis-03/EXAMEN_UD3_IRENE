package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Olivas {

    static void main() {

        Scanner read = new Scanner(System.in);

        System.out.println("**** BIENVENIDO AL OLIVÓMETRO ****");
        System.out.println("Introduce el tamaño del bancal");


        System.out.println("Ancho:");
        int Ancho = read.nextInt();

        System.out.println("Alto:");
        int Alto = read.nextInt();

        System.out.println("Introduce (por hileras) los kg por árbol de tu bancal:");
        Ancho = read.nextInt();
        read.nextLine();
        String[][] matriz = new String[Alto][Ancho];

        for (int i = 0; i < matriz.length; i++) {

            String[] fila = read.nextLine().split(" ");

            if (fila.length == matriz[i].length){
                for (int j = 0; j < matriz[i].length; j++) {
                    matriz[i][j] = fila[j];

                }
            } else {
           }
        }

        for (String[] fila : matriz ) {
            System.out.println(Arrays.toString(fila));
        }

        System.out.println("=================================");
        System.out.println("MAPA tu bancal actual:");

        for (int i = 0; i < Ancho; i++){ //filas
           for (int j = 0; j < Alto; j++){ //Columnas

              System.out.print(matriz[i][j]);
            }

            System.out.println();
       }

        System.out.println("=================================");
        System.out.println("Total kg generados:");
        System.out.println("Litros totales obtenidos:");
        System.out.println("Litros por hilera:");


    }
}
