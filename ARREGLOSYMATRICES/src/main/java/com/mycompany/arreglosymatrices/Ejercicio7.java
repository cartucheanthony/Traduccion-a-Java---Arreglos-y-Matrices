/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arreglosymatrices;

/**
 *
 * @author Anthony Sebastian Cartuche Vacacela
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int sumaTotal = 0;

        for (int i = 0; i < matriz.length; i++) { 
            for (int j = 0; j < matriz[i].length; j++) { 
                System.out.print("Ingrese el numero para posicion [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();
                sumaTotal += matriz[i][j]; 
            }
        }

        System.out.println("Suma total de todos los elementos: " + sumaTotal);

        entrada.close();
    }
}
