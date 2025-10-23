//Ejercicio 3
//Calcular el número de pulsaciones que una persona debe tener por cada 10 segundos de ejercicio, si la fórmula es: número de pulsaciones = (220 - edad)/10

import java.util.Scanner;
public class Ejercicio3
{
	public static void main(String args[])
	{
		Scanner ps = new Scanner(System.in);
		System.out.println("Escribe la edad de la persona: ");
		float edad=0;
		float segundos=10;
		double resultado=0;
		edad=ps.nextFloat();
		resultado=(220-edad/segundos);

		System.out.printf("El número de pulsaciones es: %.2f", resultado);

	}
}