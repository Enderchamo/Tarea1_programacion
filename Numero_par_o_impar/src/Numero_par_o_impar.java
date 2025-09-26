/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vicma
 */


public class Numero_par_o_impar {
    
    //Realizar un programa que ingresado un numero, me indique si es par o impar.
    
    public static void main(String[] args) {
        
        int a=7;
        
        if (a % 2 == 0) {  //If que revisa si el numero es par.
           
            System.out.println(" El numero: "+(a)+" es par.");    //Print cuanto el numero es par.
        }
        
        else{  //Else que mostrara cuando el numero sea impar.
         
            System.out.println(" El numero:  "+(a)+" es impar.");    //Print cuanto el numero es impar.
        }
        
        
    }
 
}
