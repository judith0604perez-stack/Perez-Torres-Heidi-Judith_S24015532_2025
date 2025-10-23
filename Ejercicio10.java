//Ejercicio10
//Un alumno desea saber cuál será su promedio general en las tres materias más difíciles que cursa y cuál será el promedio que obtendrá

import java.util.Scanner;
public class Ejercicio10 
{
	public static void main(String[] args)
	{
    
        Scanner cp = new Scanner(System.in);
        double calf1 = 0;
	double calf2 = 0;
	double calf3 = 0;
	double promedio = 0;

	System.out.println("Ingrese la primera calificación: ");
	calf1 = cp.nextDouble();
	System.out.println("Ingrese la segunda calificación: ");
	calf2 = cp.nextDouble();
	System.out.println("Ingrese la tercera calificación: ");
	calf3 = cp.nextDouble();
	
	promedio = (calf1 + calf2 + calf3) / 3;
	
	System.out.println("Su promedio es de: " + String.format("%.2f", promedio));
	
	cp.close();
	
    
    }
}