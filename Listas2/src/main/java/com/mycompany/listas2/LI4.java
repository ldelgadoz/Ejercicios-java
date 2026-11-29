/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listas2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class LI4 {
    /*4. Crea un programa en Java para gestionar una lista de números utilizando tanto un ArrayList
como un array convencional. El programa permitirá realizar operaciones básicas como agregar
números, calcular la suma y encontrar el número más grande en ambas estructuras.*/
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);

        System.out.print("¿Cuántos números vas a introducir? ");
        int cantidad = datos.nextInt();

        int[] array = new int[cantidad];
        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Introduce el número " + (i + 1) + ": ");
            int num = datos.nextInt();
            array[i] = num;
            lista.add(num);
        }

        int sumaArray = 0;
        int mayorArray = array[0];

        for (int i = 0; i < array.length; i++) {
            sumaArray += array[i];
            if (array[i] > mayorArray) {
                mayorArray = array[i];
            }
        }

        int sumaLista = 0;
        int mayorLista = lista.get(0);

        for (int i = 0; i < lista.size(); i++) {
            sumaLista += lista.get(i);
            if (lista.get(i) > mayorLista) {
                mayorLista = lista.get(i);
            }
        }

        System.out.println("\n--- RESULTADOS ARRAY ---");
        System.out.println("Suma: " + sumaArray);
        System.out.println("Mayor: " + mayorArray);

        System.out.println("\n--- RESULTADOS ARRAYLIST ---");
        System.out.println("Suma: " + sumaLista);
        System.out.println("Mayor: " + mayorLista);
    }

    }
    

