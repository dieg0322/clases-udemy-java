package com.udemy.clases.calculos;

import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {

        int numero;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el numero: ");
        numero = sc.nextInt();
        sc.close();
        if (numero >= 18 && numero <= 20) {
            System.out.println("Excelente");
        }else if (numero >= 15 && numero <= 17) {
            System.out.println("Muy bueno");
        }else if (numero >= 11 && numero <= 14) {
            System.out.println("Aprobado");
        }else if (numero >= 0 && numero <= 10) {
            System.out.println("Desaprobado");
        }else{
            System.out.println("Ingrese una nota valida");
        }


        for (numero = 1; numero <= 10; numero++) {}

    }
}
