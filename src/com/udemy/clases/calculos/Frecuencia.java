package com.udemy.clases.calculos;

import java.util.ArrayList;
import java.util.List;

public class Frecuencia {
    public static void main(String[] args) {
        List<Integer> numero = new ArrayList<>();
        numero.add(7);
        numero.add(3);
        numero.add(5);
        numero.add(5);
        numero.add(8);
        numero.add(1);
        numero.add(5);
        numero.add(3);

        Integer frecuencia = 0;
        Integer elemento = 5;
        for (Integer n : numero) {
            if (n.equals(elemento)) {
                frecuencia++;
            }
        }
        System.out.println("frecuencia = " + frecuencia);
    }
}
