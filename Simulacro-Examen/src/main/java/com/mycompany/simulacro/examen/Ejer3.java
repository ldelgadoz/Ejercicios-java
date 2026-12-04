/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simulacro.examen;

import java.util.Scanner;

/**
 *
 * @author DIT-MAÑANA
 */
public class Ejer3 {
    /*
    3. Crea una Matriz para almacenar cada estudiante, y las siguientes propiedades:
     nombre, apellidos,nota1,nota2,nota3.
    Operaciones
     Solicita al usuario ingresar información para al menos tres estudiantes.
     Para cada estudiante, pide su nombre y las notas obtenidas en diferentes asignaturas.
     Muestra en la consola la lista de estudiantes con sus respectivas notas.
     Calcula y muestra el promedio de notas de cada estudiante.
     Calcula y muestra el promedio de notas de todas las asignaturas.
     Identifica y muestra en la consola el estudiante con el promedio de notas más alto.
     Identifica y muestra en la consola el estudiante con el promedio de notas más bajo.

    */
    public static void main(String[] args) {
        System.out.print("Cuantos estudiantes quieres añadir? tienen que ser al menos 3");
        boolean valido = false;
        Scanner datos = new Scanner (System.in);
        int n = datos.nextInt();
        
        while(n<3){
        System.out.print("Introduce un numero de estudiantes MAYOR O IGUAL QUE 3: ");
        n = datos.nextInt();   
        }
        String[][] datosE = new String[n][2];
            double[][] notas = new double[n][3];
            
            for (int i = 0; i<datosE.length;i++){
                System.out.println("Introduce el nombre del estudiante "+(i+1)+": ");
                String nombre = datos.nextLine();
                datosE[i][0] = nombre;
                datos.nextLine();
                System.out.println("Introduce el apellido del estudiante "+(i+1)+": ");
                String apellido = datos.nextLine();
                datosE[i][1] = apellido;
                
                for(int j = 0; j<3;j++){
                    System.out.println("Introduce la nota "+(j+1)+": ");
                    double nota = datos.nextDouble();
                    notas[i][j] = nota;
                }
                
            }
            System.out.println("=== LISTA DE ESTUDIANTES ===");
            for (int i = 0; i < n; i++) {
                System.out.println(datosE[i][0] + " " + datosE[i][1] + " -> Notas: " +notas[i][0] + " | " + notas[i][1] + " | " + notas[i][2]);
            }
            
            //Queda terminarlo que me da pereza este en concreto 
    }
}
    

