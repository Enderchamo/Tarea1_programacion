/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tabla_de_multiplicar;

/**
 *
 * @author Vicma
 */
public class Tabla_de_multiplicar {

//   Realizar un programa que mediante la utilización de bucles, debe permitir imprimir cualquier tabla de multiplicar.
      
    public static void main(String[] args) {
        
        int multiplicando= 0; //Declaro mi variable que sera multiplicada.
        int multiplicador= 5; //Declaro mi variable que va a multiplicar.
        int Producto= 0;      //Varaible para el resultado de la multipliacion.
        
        do {
            
            Producto= multiplicando*multiplicador; //Multiplicacion para obtener el producto.
            
            multiplicando= multiplicando+1 ; //Le sumo uno a el multiplicando para que incremente.
            
            System.out.println((multiplicador)+" * "+(multiplicando)+" = "+Producto); //Print para mostrar el resultado.
            
            
        } while (multiplicando <=12); //Aqui limito la longitud de la tabla hasta el 12.
       
    }   
}
