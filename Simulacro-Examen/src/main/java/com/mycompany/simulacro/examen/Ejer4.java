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
public class Ejer4 {
    
    /*
    4. Crea un menú que permita al usuario seleccionar la operación que desea realizar. Solicita al
    usuario ingresar los números necesarios para realizar las operaciones según el menú.
     Suma de dos números.
     Resta de dos números.
     Multiplicación de dos números.
     División de dos números.
     Operaciones Avanzadas:
     Cálculo del seno de un ángulo.
     Cálculo del coseno de un ángulo.
     Redondeo de un número decimal al entero más cercano.
     Potencia de un número elevado a otro.
    Operaciones
     Mostrar el valor de la constante pi (Math.PI).
     Mostrar el valor de la constante de Euler (Math.E).
     Calcular y mostrar el logaritmo natural de un número.

    */
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);
        int opcion;
        do{
            System.out.println("=== MENU OPERACIONES ===");
            System.out.println("1. Suma de dos numeros");
            System.out.println("2. Resta de dos numeros");
            System.out.println("3. Multiplicación de dos numeros");
            System.out.println("4. Division de dos numeros");
            System.out.println("--- operaciones avanzadas ---");
            System.out.println("5. Cálculo del seno de un angulo");
            System.out.println("6. Calculo del coseno de un angulo");
            System.out.println("7. Redondeo de un numero deciaml al entero mas cercano");
            System.out.println("8. Potencia de un numero elevado a otro");
            System.out.println("9. Mostrar el valor de PI");
            System.out.println("10. Mostrar el valor de Euler");
            System.out.println("11. Calcular y mostrar el logaritmo natural de un numero");
            System.out.println("0. SALIR");
            System.out.println();
            System.out.print("Introduce una opción: ");
            opcion = datos.nextInt();
            System.out.println();
            int n1;
            int n2;
            if (opcion == 1){
                System.out.print("Introduce el primer numero:");
                n1 = datos.nextInt();
                datos.nextLine();
                System.out.print("Introduce el segundo numero: ");
                n2 = datos.nextInt();
                System.out.println("La suma de los dos numeros es: "+(n1+n2));
            }
            else if (opcion == 2){
                System.out.print("Introduce el primer numero:");
                n1 = datos.nextInt();
                datos.nextLine();
                System.out.print("Introduce el segundo numero: ");
                n2 = datos.nextInt();
                System.out.println("La resta de los dos numeros es: "+(n1-n2));
            }                   
            else if (opcion == 3){
                System.out.print("Introduce el primer numero:");
                n1 = datos.nextInt();
                datos.nextLine();
                System.out.print("Introduce el segundo numero: ");
                n2 = datos.nextInt();
                System.out.println("La Multiplicación de los dos numeros es: "+(n1*n2));
            }            
            else if (opcion == 4){
                System.out.print("Introduce el primer numero:");
                n1 = datos.nextInt();
                datos.nextLine();
                System.out.print("Introduce el segundo numero: ");
                n2 = datos.nextInt();
                if(n2 == 0){
                    System.out.println("No hacemos divisiones entre 0");
                }
                else{ 
                    System.out.println("La division de los dos numeros es: "+(n1/n2));
                }   
            }
            else if (opcion == 5){
                System.out.print("Introduce el angulo en grados: ");
                double grados = datos.nextDouble();
                double radianes = Math.toRadians(grados);
                double seno = Math.sin(radianes);
                System.out.println("El seno es: "+seno);
            }
            else if (opcion == 6){
                System.out.print("Introduce el angulo en grados: ");
                double grados = datos.nextDouble();
                double radianes = Math.toRadians(grados);
                double coseno = Math.cos(radianes);
                System.out.println("El coseno es: "+coseno);
            } 
            else if (opcion == 7){
                System.out.print("Introduce un numero para redondearlo: ");
                int n = datos.nextInt();
                
                System.out.println("El redondeo al entero mas cercano es: "+ Math.ceil(n));
                
            }
            else if (opcion == 8){
                System.out.print("Introduce el numero al que quieres que se potencie: ");
                n1 = datos.nextInt();
                System.out.println();
                System.out.print("A que numero lo quieres elevar?: ");
                n2 = datos.nextInt();
                System.out.println("El numero elevado da: "+Math.pow(n1,n2));
            }
            else if (opcion == 9){
                System.out.println("El valor de PI es: "+Math.PI);
            }
            else if (opcion == 10){
                System.out.println("El valor de Euler es: "+Math.E);
            }
            else if(opcion == 11){
                System.out.print("Introduce un numero: ");
                double n = datos.nextDouble();
                System.out.println("El logaritmo natural de el numero es: "+Math.log(n));
                
            }
            else if(opcion == 0){
                System.out.println("Hasta pronto");
            }
            else{
                System.out.println("Eso no es una opción");
            }
                        
        }while(opcion != 0);

    }
    
}
