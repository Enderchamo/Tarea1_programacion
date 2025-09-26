/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vicma
 */
public class Numeros_pares_del_2_al_100 {
    
    //Realizar un programa que imprima los números pares del 2 al 100 utilizando ciclos "while".
    
    public static void main(String[] args) {
        
    int i= 0; //Creacion de mi variable iniciada en 0.
    
    System.out.println("-----------------------------------------------");
    System.out.println(" A continuacion los numeros pares del 2 al 100:");  //Print para mostrar lo que va a pasar.
    System.out.println("-----------------------------------------------");
        
         while(i<100){     //Creacion del ciclo while usando la variable creada anteriormente.
                           //Indica que mientras i sea menor a 100 hara lo siguiente. 
                           
             i = i+1;          //Operacion para aumentear el valor de i.
             
             if(i%2==0){       //If para verificar si es par, al dividir un numero si es para el residuo sera cero.
                 
                   System.out.println(" "+(i));      //Mostrar el numero si es par.
            }          
        }         
    }           
}
