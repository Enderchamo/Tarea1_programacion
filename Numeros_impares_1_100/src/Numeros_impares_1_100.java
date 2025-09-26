/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vicma
 */
public class Numeros_impares_1_100 {
    
  //Realizar un programa que imprima los números impares del 1 al 100 utilizando ciclos "for".
    
    public static void main(String[] args) {
              
        for (int i = 1; i < 100; i++) {  //Creacion de mi bucle for indicando que comienza en 1 y que siga aumentando hasta que la i sea mayor a 100.
            
            if (i%2!=0) {     //Creacion de if que hace que se imprima el valor si el residuo del numero dividido entre 2 es diferente a cero.
                              //Ya que un numero impar al dividirse entre 2 no da 0 de residuo.
                
                System.out.println(i);   //Muestra en pantalla el numero si es impar.
            }         
        }     
    }
    
}
