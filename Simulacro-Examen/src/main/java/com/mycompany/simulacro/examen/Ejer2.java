/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simulacro.examen;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author DIT-MAÑANA
 */
public class Ejer2 {
    /*
    2. Escribe un programa en Java que implemente un juego de adivinanza. El programa debe
    generar un número aleatorio entre 1 y 100 y desafiar al usuario a adivinar ese número.
    Proporciona pistas al usuario indicando si el número a adivinar es mayor o menor que el
    número ingresado.
    Operaciones
     Utiliza la clase Random para generar un número aleatorio entre 1 y 100.
     Implementa un bucle que permita al usuario ingresar números hasta que adivine
    correctamente o decida salir del juego.
     Muestra un mensaje al usuario solicitándole que ingrese un número.
     Utiliza condicionales anidadas para comparar el número ingresado por el usuario con
    el número aleatorio generado.
     Si el número es correcto, muestra un mensaje de felicitación y termina el juego.
     Si el número es incorrecto, proporciona pistas indicando si el número a adivinar es
    mayor o menor.
     Permite al usuario salir del juego en cualquier momento ingresando un valor especial
    (por ejemplo, 0).
    */
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        Random rnd = new Random();
        
        System.out.println("Empieza el juego, tienes que adivinar un numero entre el 1 y el 100 si te rindes introduce 0 y sal, te dare pistas de si te acercas o no");
        int ns = rnd.nextInt(1,101);
        int n;
        boolean acertaste = false;
        do{
            System.out.println("Introduce un numero: ");
            n = datos.nextInt();
            if(n == ns){
                acertaste = true;
            }
            else if(n >ns && n < 101){
                System.out.println("Tu numero es mayor que el secreto prueba uno mas bajo ");
            }
            else if (n < ns && n <101){
                System.out.println("Tu numero es menor que el secreto prueba uno mas alto");
            }
            else{
                System.out.println("Ese numero no entra en el rango deseado");
            }
        }while(n != ns);
        if (acertaste == true){
            System.out.println("Felicidades, lo lograste");
        }
        else{
            System.out.println("Se que no es facil una lastima que te rindas");
        }
    }
    
}
