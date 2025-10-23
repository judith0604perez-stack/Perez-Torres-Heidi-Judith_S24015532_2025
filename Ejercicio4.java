//Ejercicio4
//Realizar un programa que calcule la edad de una persona

import java.util.Scanner;
public class Ejercicio4
{
	public static void main(String args[])
	{
	Scanner cp = new Scanner(System.in);
		int nacimiento=0;
		int actual=10;
		int resultado=0;

	System.out.println("Escribe el año de nacimiento de la persona: ");
		nacimiento=cp.nextInt();

	System.out.println("Escribe el año actual: ");
		actual=cp.nextInt();
		resultado=(actual-nacimiento);


		System.out.println("La edad es: " + resultado);

	}
}

