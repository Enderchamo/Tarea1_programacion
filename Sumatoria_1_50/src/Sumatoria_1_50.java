/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vicma
 */

public class Sumatoria_1_50 {
    
    public static void main(String[] args) {
        
        // Realizar un programa que imprima la sumatoria de los números del 1 al 50 utilizando ciclos "do while".
        
        int i=1;      //Creo la variable que se va a sumar con la suma acumulada y me servira de control para parar el bucle.
        int suma=0;   //Aqui se va a guardar la suma acumulada.
        
        
        do {                  //Accion a realizar .
            
            suma= i+suma;     //Se va a sumar la varuable i con la variable suma osea la suma acumulada.
            
            i= i+1;            //Para que la variable que se suma con la suma acumulada aumente progresivamente.
            
            
        } while (i<=50);    //Condicion para finalizar el bucle.
        
        System.out.println(" La suma de los numeros del 1 al 50 es: "+suma); //Salida con la sumatoria de todos los numeros.
    }
    
}
