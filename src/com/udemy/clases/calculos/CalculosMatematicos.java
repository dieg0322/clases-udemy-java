package com.udemy.clases.calculos;

import java.util.Scanner;

public class CalculosMatematicos {
    public static void main(String[] args) {
        Integer numero1;
        Integer numero2;

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el primer número: ");
        numero1 = sc.nextInt();
        System.out.println("Ingrese el segundo número: ");
        numero2 = sc.nextInt();

        int suma = numero1 + numero2;
        int resta = numero1 - numero2;
        int multiplicacion = numero1 * numero2;
        if (numero2 != 0) {
            double division = (double) numero1 / numero2;
            System.out.println("Division: " + division);
        } else {
            System.out.println("No se puede dividir entre cero");
        }
        System.out.println("suma = " + suma);
        System.out.println("resta = " + resta);
        System.out.println("multiplicacion = " + multiplicacion);



    }
}
