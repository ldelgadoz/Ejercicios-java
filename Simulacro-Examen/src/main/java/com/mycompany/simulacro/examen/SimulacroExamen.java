/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simulacro.examen;

import java.util.Scanner;

/**
 *
 * @author DIT-MAÑANA
 */
public class SimulacroExamen {

    /*
        1. Escribe un programa en Java que implemente una calculadora básica utilizando la estructura
    switch. La calculadora debe ser capaz de realizar operaciones simples como suma, resta,
    multiplicación y división.
    Operaciones
     Solicita al usuario ingresar dos números y seleccionar la operación que desea realizar
    (suma, resta, multiplicación o división).
     Implementa una estructura switch para realizar la operación seleccionada por el
    usuario.
     Muestra en la consola el resultado de la operación.
     Devuelve el resultado de las operaciones sin posiciones decimales
     Si el usuario elige la operación de división y el segundo número es cero, muestra un
    mensaje de error indicando que la división por cero no está permitida.
    Entregar:
 Archivo .java
    */
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        String operacion;
        
        System.out.print("Introduce el primer numero: ");
        int n1 = datos.nextInt();
        System.out.println();
        System.out.print("Introcue el segundo numero: ");
        int n2 = datos.nextInt();
        System.out.println();
        
        System.out.print("Introduce el signo para operar (+,-,/,*): ");
        String operador = datos.next();
        
        switch(operador){
            case "+":
                System.out.println(n1+n2);
                break;
            case "-":
                System.out.println(n1-n2);
                break;
            case "*":
                System.out.println(n1*n2);
                break;
            case "/":
                if (n2 !=0){
                    System.out.println(n1/n2);
                }
                else{
                    System.out.println("Las divisiones entre 0 no estan permitidas");
                }
               
        }   
        
        
    }
}
