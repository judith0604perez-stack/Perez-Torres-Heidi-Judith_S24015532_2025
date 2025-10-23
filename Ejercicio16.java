//Ejercicio16
//Dado un número N, despliegue dicho número y se despliegue un mensaje diciendo si dicho número es Par o Non.

import java.util.Scanner;

public class Ejercicio16 
{
	public static void main(String args[])
	{
    
        Scanner nn = new Scanner(System.in);
		int num = 0;
        System.out.print("Ingresa un numero: ");
        num = nn.nextInt();
        
        if(num % 2 == 0)
	{
	System.out.println("El numero " + num + " es par");
        }
	else
	{
	System.out.println("El numero " + num + " es impar");
        
        nn.close();
    	}
    }
}