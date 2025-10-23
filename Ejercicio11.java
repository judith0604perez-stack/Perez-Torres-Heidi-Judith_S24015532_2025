//Ejercicio11
//Elabore un programa que lea tres valores diferentes y determine el mayor, el menor y el promedio, o en su caso si son iguales.

import java.util.Scanner;

public class Ejercicio11 
{
	public static void main(String args[]) 
	{
	Scanner vd =new Scanner(System.in);
    		int num1, num2, num3;
		float suma = 0;
		double promedio = 0;
 
	System.out.println("Introduzca el primer número: ");
		num1 = vd.nextInt();
	System.out.println("Introduzca el segundo número: ");
		num2 = vd.nextInt();
	System.out.println("Introduzca el tercer número: ");
		num3 = vd.nextInt();
	
	if(num1 > num2)
	{
		if(num1 > num3)
		{
			System.out.println("El mayor es: " + num1);
		}
		else
		{
			System.out.println("El mayor es: " + num3);
		}
		}
		else if(num2 > num3)
		{
			System.out.println("El mayor es: " + num2);
		}
		else
		{
			System.out.println("El mayor es: " + num3);
		}

	if(num1 < num2)
	{
		if(num1 < num3)
		{
			System.out.println("El menor es: " + num1);
		}
		else
		{
			System.out.println("El menor es: " + num3);
		}
		}
		else if(num2 > num3)
		{
			System.out.println("El menor es: " + num2);
		}
		else
		{
			System.out.println("El menor es: " + num3);
		}
		
		suma = (num1 +num2 + num3);
		promedio = (suma/3);
			System.out.println("El promedio es: " + promedio);
	}
}
