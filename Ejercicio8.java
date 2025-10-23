//Ejercicio8
//Suponer que un individuo desea invertir su capital en un banco y desea saber, ¿Cuánto dinero ganará después de un mes si el banco?, si el pago es en razón de 2% mensual.

import java.util.Scanner;

public class Ejercicio8
{
	public static void main(String args[])
	{
    
        Scanner cb = new Scanner(System.in);
        double capital = 0;
	double capitalFinal = 0;
	System.out.println("Ingresa el capital a invertir: ");
        capital=cb.nextDouble();
        capitalFinal = capital + (capital * 0.02);
        
        System.out.println("Su ganancia sera de. " + (capital * 0.02));
        System.out.println("Con un capital final de: " + capitalFinal);
        
        cb.close();
    
    }
}