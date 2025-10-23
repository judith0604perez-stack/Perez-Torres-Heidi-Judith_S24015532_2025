//Ejercicio9
//Calcular el nuevo salario de un obrero si obtuvo un incremento del 25% sobre su salario anterior.

import java.util.Scanner;

public class Ejercicio9
{
	public static void main(String args[])
	{
    
        Scanner ns = new Scanner(System.in);
        double salario = 0;
	double incremento = 0.25;
	double salarionuevo = 0;
	System.out.println("Ingresa el salario anterior: ");
        salario=ns.nextDouble();
        salarionuevo = salario + (salario * incremento);
        
        System.out.println("Su salario actual es: " + salario);
        System.out.println("Su nuevo salario es : " + salarionuevo);
        
        ns.close();
    
    }
}