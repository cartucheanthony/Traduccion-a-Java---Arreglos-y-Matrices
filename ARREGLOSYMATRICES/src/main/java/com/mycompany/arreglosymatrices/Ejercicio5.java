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

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] numeros = new int[12];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese un numero positivo para la posicion " + i + ": ");
            int valor = entrada.nextInt();

            numeros[i] = valor + i;
        }

        System.out.println(" Arreglo modificado ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }

        entrada.close();
    }
}
