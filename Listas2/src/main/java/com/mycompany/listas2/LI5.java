/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.listas2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author DIT-MAÑANA
 */
public class LI5 {
    /*5.Se pregunta por pantalla al usuario si desea guardar números utilizando array o arraylist
• Si elige array, se van pidiendo por pantalla los valores hasta que se introduce el valor
cero. En ese momento se visualizarán los que se han tecleado.
o Preguntamos si queremos saber cual es el mayor. Si teclea si, se muestra el valor
mayor.
o Preguntamos si desea buscar un valor. Si teclea si, se pide el valor y se
comprueba que está en la estructura.
• Si elige arraylist, se van pidiendo por pantalla los valores hasta que teclea un número
negativo. En ese momento se visualizan todos los tecleados anteriormente.
o Preguntamos si queremos saber cual es el mayor. Si teclea si, se muestra el valor
mayor.
• Preguntamos si desea buscar un valor. Si teclea si, se pide el valor y se comprueba que
está en la estructura*/
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        int o1;
        
        do{
            System.out.println("1. Guardar numeros utilizando array");
            System.out.println("2. Guardar numero utilizando ArrayList");
            System.out.println("0. Salir");
            
            System.out.print("Introduce una opcion: ");
            o1 = datos.nextInt();
            
            if (o1 == 1){
                System.out.println("Introduce los valores. (indica 0 para parar): ");
                int numero = datos.nextInt();
                int [] lista = new int[100];
                int cantidad = 0;
                while (numero !=0){
                    lista[cantidad] = numero;
                    System.out.println("Introduce los valores. (indica 0 para parar): ");
                    numero = datos.nextInt();
                    cantidad +=1;
                }
                System.out.println("Numeros introducidos");
                for (int i = 0; i<cantidad; i++){
                    System.out.print(lista[i]+" ");
                }
                System.out.print("¿Deseas saber cual es el mayor? (si/no): ");
                String respuesta = datos.next();
                if(respuesta.equalsIgnoreCase("si")){
                    int mayor = lista[0];
                    for(int i = 0; i<cantidad;i++){
                        if (lista[i]> mayor){
                            mayor = lista[i];
                        }
                    }
                    System.out.println("El valor mayor es: "+mayor);
                }
                System.out.println("Desea buscar un valor ? (si/no): ");
                respuesta = datos.next();
                if (respuesta.equalsIgnoreCase("si")){
                    int valor;
                    System.out.print("Introduce el valor que quiere buscar: ");
                    valor = datos.nextInt();
                    boolean encontrado = false;
                    for (int i = 0; i<cantidad ; i++){
                        if (lista[i] == valor){
                            System.out.println("Valor encontrado en la posicion: "+i);
                            encontrado = true;
                        }
                    }
                    if (encontrado == false){
                        System.out.println("No se ha encontrado el valor");
                    }
                }
                
                
            }
            else if (o1 == 2) {
                ArrayList<Integer> numeros = new ArrayList<>();
                System.out.println("Se le pediran numeros (introduzca un numero negativo para dejar de agregar nums)");
                int numeros2 = datos.nextInt();

                while (numeros2 >= 0) {
                    numeros.add(numeros2);
                    System.out.println("Introduzca numeros: ");
                    numeros2 = datos.nextInt();
                }

                System.out.print("Numeros introducidos: ");
                for (int i = 0; i < numeros.size(); i++) {
                    System.out.print(numeros.get(i) + " ");
                }
                System.out.println();
                System.out.print("¿Deseas saber cual es el mayor? (si/no): ");
                String respuesta = datos.next();
                
                if (respuesta.equalsIgnoreCase("si")) {
                    int mayor = numeros.get(0);
                    for (int i = 1; i < numeros.size(); i++) {
                        if (numeros.get(i) > mayor) {
                            mayor = numeros.get(i);
                        }
                    }
                    System.out.println("El valor mayor es: " + mayor);
                }
                
                System.out.print("¿Desea buscar un valor? (si/no): ");
                respuesta = datos.next();
                
                if (respuesta.equalsIgnoreCase("si")) {
                    System.out.print("Introduce el valor que quiere buscar: ");
                    int valor = datos.nextInt();
                    boolean encontrado = false;
                    
                    for (int i = 0; i < numeros.size(); i++) {
                        if (numeros.get(i) == valor) {
                            System.out.println("Valor encontrado en la posicion: " + i);
                            encontrado = true;
                            break;
                        }
                    }
                    
                    if (!encontrado) {
                        System.out.println("No se ha encontrado el valor");
                    }
                }
            }
        }while (o1 != 0);
        System.out.println("Hasta pronto");
    }
}
