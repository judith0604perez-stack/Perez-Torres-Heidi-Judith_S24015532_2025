//Ejercicio17
//Dado un número N, despliegue el número y despliegue un mensaje diciendo si dicho número es Primo o no.

import java.util.Scanner;

public class Ejercicio17 
{
	public static void main(String args[])
	{
    
        Scanner pv = new Scanner(System.in);
        int num = 0;
        System.out.println("Ingrese un numero: ");
        num = pv.nextInt();
        
        if(num > 1) {
            int i = 2;
            boolean primo = true;
            while( i < num) {
                if(num % i == 0) {
                    primo = false;
                    i++;
                    break;
                }  
                i++;
            }
            
            if(primo) 
		System.out.println("El numero " + num + " es primo");
            else 	
		System.out.println("El numero " + num + " no es primo");
            
        } else {
            System.out.println("El numero debe de ser mayor a 1");
        }
        
        pv.close();
    
    }
}