//Ejercicio 2
//Dado el valor de un número que corresponde al radio de una circunferencia, calcule y despliegue la longitud de la misma y el área del circulo correspondiente.

import java.util.Scanner;
public class Ejercicio2Circulo
{
	public static void main(String args[])
	{
		Scanner cl = new Scanner(System.in);
		System.out.println("Escribe la medida del radio del circulo: ");
		double radio=0;
		double area=0;
		double circunferencia=0;
		double pi=3.1416;
		radio=cl.nextDouble();
		circunferencia=(radio*2*pi);
		area=(radio*radio*pi);
		System.out.printf("La circunferencia es: %.2f", circunferencia);
		System.out.println("  ");
		System.out.printf("El área es: %.2f", area);

	}
}