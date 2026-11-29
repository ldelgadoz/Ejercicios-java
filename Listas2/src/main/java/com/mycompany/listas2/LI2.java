/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listas2;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author DIT-MAÑANA
 */
public class LI2 {
    public static void main(String[] args) {
        Scanner datos = new Scanner (System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        Random rnd = new Random();
        
        /*2.Diseña un programa que almacena n números aleatorios, positivos. Se pide:
• Imprimir todos los valores del arraylist
• Mostrar cual es el primer valor
• Mostrar el último valor
• Se pide por pantalla al usuario si desea almacenar algún valor, si teclea si, se almacena
el valor tecleado en el arralist.*/
     
        
        System.out.print("Cuantos numeros aleatorios quieres que tenga el arreglo?: ");
        int n = datos.nextInt();
        System.out.println("SE GENERA ARREGLO ALEATORIO CON POSITIVOS");
        for(int i = 0; i<n;i++){
            int numeroA = rnd.nextInt(1,101);
            numeros.add(i,numeroA);
        }
        System.out.println("Mostramos arreglo");
        
        System.out.println(numeros);
        System.out.println("Mostramos el primer valor");
        
        System.out.println(numeros.get(0));
        System.out.println("Mostramos el ultimo valor");
        
        System.out.println(numeros.get(n));
        
        String opcion;
        System.out.print("Quieres añadir un nuevo valor?: ");
        opcion = datos.nextLine();
        if (opcion.equalsIgnoreCase("si")){
            System.out.print("Introduce un numero");
            int numero = datos.nextInt();
            if (numero <0){
                System.out.println("Ese numero no es valido el array es de positivos");
            }
            else{
                numeros.add(numero);
                System.out.println("El numero añadido es"+numero);
            }
        }
        else if (opcion.equalsIgnoreCase("no")){
            System.out.println("Hasta pronto");
        }
        else{
            System.out.println("Eso no es una opcion");
        }
        
    }
        
        
        
        
        
        
        
        
    }
    

