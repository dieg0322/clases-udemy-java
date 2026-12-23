package com.udemy.clases.calculos;

import java.util.Scanner;

public class Pruebas {

    public static void main(String[] args) {

        int numero;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el numero: ");
        numero = sc.nextInt();

        if (numero == 0) {
            System.out.println("La division entre 0 es imposible");
        } else {
            String paridad = (numero % 2 == 0) ? "El numero es par" : "El numero es impar";
            System.out.println(paridad);

            String tipoNumero = (numero > 0) ? "El numero es positivo" : "El numero es negativo";
            System.out.println(tipoNumero);
        }
    }
}
