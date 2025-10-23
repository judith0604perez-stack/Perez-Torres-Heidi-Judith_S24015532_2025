//Ejercicio19
// En un hospital existen tres áreas: Ginecología, Pediatría, Traumatología. El presupuesto anual del hospital se reparte conforme a la sig. tabla:
 //Área			 Porcentaje del presupuesto
//Ginecología 				40%
//Traumatología 			30%
//Pediatría 				30%
//Obtener la cantidad de dinero que recibirá cada área, para cualquier monto presupuestal.

import java.util.Scanner;

public class Ejercicio19
{
	public static void main(String args[])
	{
    
        Scanner hh = new Scanner(System.in);
        double presupuesto= 0;
	double ginecologia = 0;
	double traumatologia = 0;
	double pediatria = 0;
	
        System.out.println("Ingrese el presupuesto anual para el hospital: ");
        presupuesto= hh.nextDouble();
        
        ginecologia = presupuesto * 0.40;
        traumatologia = presupuesto * 0.30;
        pediatria = presupuesto * 0.30;
        
        System.out.println("El presupuesto anual del hospital es: $" + presupuesto);
        System.out.println("El area de ginecologia recibira: $" + ginecologia);
        System.out.println("El area de traumatologia recibira: $" + traumatologia);
        System.out.println("El area de pediatria recibira: $" + pediatria);
        
        hh.close();
    
    }
}
