//Ejercicio18
//Dado cierto tiempo de una llamada telefónica, determinar la cantidad total a pagar teniendo en cuenta lo siguiente.
//A) Toda llamada hasta de tres minutos cuesta N$10.00
//B) El minuto adicional cuesta N$1.00

import java.util.Scanner;

public class Ejercicio18
{
	public static void main(String args[])
	{
    
        Scanner mn = new Scanner(System.in);
        int minutos = 0;
	double costo = 0;
	
        System.out.print("¿Cuantos minutos duro la llamada?: ");
        minutos = mn.nextInt();
        
        if(minutos <= 3) 
		costo = 10;
        else costo = 10 + (minutos - 3);
        
        System.out.println("El costo de la llamada es de: $" + costo);
        
        mn.close();
            
    }
}

