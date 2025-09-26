/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vicma
 */
public class Mayor_de_2_numeros {
    
   //Realizar un programa que dado dos números, me indique cual es el mayor y cual es el menor de ambos.
    
    public static void main(String[] args) {
        
        int a= 45; //Mi variable contenedora de un numero(en este caso el numero menor)
        int b= 78; //Mi variable contenedora de un numero(en este caso el mayor)
        
        if (a>b) { //if para comparar el la variable a con la b, y determinar si a es mayor que b
            
            System.out.println((a)+" es mayor que "+(b)+"."); //Mensaje a mostrar si a es mayor a>b.       
        }
        
        else{  //Else para en caso contrario, que b sea mayor b>a entonces psasra a el print. 
        
            System.out.println((b)+" es mayor que "+(a)+"."); //Mensaje para mostrar que b>a
        
        }    
        
        
    }
}
