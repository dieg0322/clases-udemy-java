package com.udemy.clases.calculos;

import java.util.ArrayList;
import java.util.List;

public class NumeroMayor {
    public static void main(String[] args) {
        List<Integer> numero = new ArrayList<>();
        numero.add(5);
        numero.add(3);
        numero.add(8);
        numero.add(2);
        numero.add(10);
        numero.add(4);

        Integer mayor = numero.getFirst();
        for (Integer n : numero) {
            if (n > mayor) {
                mayor = n;
            }
        }
        System.out.println("mayor = " + mayor);
    }
}
