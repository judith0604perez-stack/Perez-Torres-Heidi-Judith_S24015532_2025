//Ejercicio 1
import java.util.Scanner;
class Ejercicio1PieyPulgada
	{
	public static void main(String args[])
	{
	Scanner pp = new Scanner(System.in);
	double metros=0;
	int opcion=0;
	double pie=3.28084;
	double pulgada=39.37008;
	double resultado=0;
	
	System.out.println("Ingresa la cantidad de metros: ");
	metros=pp.nextDouble();
	
	System.out.println("Elige la unidad a convertir:");
	System.out.println("1.- Pies " + pie);
	System.out.println("2.- Pulgadas " + pulgada);
	opcion=pp.nextInt();

	if(opcion==1)
	{
		resultado=(metros*pie);
		System.out.printf("La conversión a pies es: %.2f", resultado ); 
	}
	else if (opcion==2)
	{
			resultado=(metros*pulgada);
			System.out.printf("La conversión a pulgadas es: %.2f", resultado );
		}
		else
		{
			System.out.printf("La conversión no es valida"); 
		
		}
	}
}