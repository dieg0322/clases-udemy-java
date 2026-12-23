package com.udemy.clases.calculos;

import java.util.Scanner;

public class AdivinaElNumero {
    public static void main(String[] args) {
        int numeroAzar = (int) (Math.random() * 10) + 1;
        int numero;

        Scanner sc = new Scanner(System.in);
        System.out.print("Adivina el número secreto: ");
        numero = sc.nextInt();
        while (numero != numeroAzar) {
            if (numero > numeroAzar) {
                System.out.print("El número secreto es menor, adivina el número secreto:");
                numero = sc.nextInt();
            } else {
                System.out.print("El número secreto es mayor, adivina el número secreto:");
                numero = sc.nextInt();
            }
        }
        System.out.println("¡Felicidades! Adivinaste el número");
        sc.close();
    }
}
