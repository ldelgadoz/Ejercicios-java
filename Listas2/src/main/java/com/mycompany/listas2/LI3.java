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
public class LI3 {
    /*3. Crea un programa en Java para gestionar una lista de nombres de asignaturas utilizando un
ArrayList. El programa permitirá agregar nuevas asignaturas, mostrar la lista de asignaturas y
buscar asignaturas por su nombre.
*/
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        ArrayList <String> asignaturas = new ArrayList<>();
        
        int opcion;
        
        do{
            System.out.println("1. Agregar asignatura");
            System.out.println("2. Mostrar lista asignaturas");
            System.out.println("3. Buscar asignatura");
            System.out.println("0. SALIR");
            
            System.out.println("Introduce una opcion: ");
            opcion = datos.nextInt();
            System.out.println();
            
            if (opcion == 1){
                System.out.print("Introduce el nombre de la asignatura: ");
                String asignatura = datos.nextLine();
                asignaturas.add(asignatura);
                System.out.println("Asignatura agregada");
            }
            else if (opcion == 2){
                System.out.println(asignaturas);
            }
            else if(opcion == 3){
                System.out.print("Introduzca el nombre de la asignatura que quiere buscar: ");
                String asignatura = datos.nextLine();
                if(asignaturas.contains(asignatura)){
                    System.out.println("La asignatura esta incluida");
                }
                else{
                    System.out.println("La asignatura no esta agregada");
                }
            }
        }while(opcion != 0);
        
        
    }
    
}
