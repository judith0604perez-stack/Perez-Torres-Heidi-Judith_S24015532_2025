//Ejercicio12
//En una organización se tiene a los empleados agrupados por categoría, los de categoría 1 ganan $20.000, los de categoría 2, $15.000, los de categoría 3, $10.000 y los de categoría 4, $7.500. Se quiere un programa que permita determinar cuánto debe pagarse a un empleado si se conoce el número de horas que trabajó durante el mes y la categoría a la que pertenece. Se sabe que a todos se les descuenta un 7.2% por concepto de salud, y si el salario total devengado (mensual) es menos de 1´000.000, se le da un subsidio del 15% sobre su salario mensual (sin descuentos).

import java.util.Scanner;
public class Ejercicio12
{
	public static void main(String[] args)
	{
        
        Scanner oo = new Scanner(System.in);
	int categoria = 0;
	int horas = 0;
	double salario = 0;
	
	
        System.out.println("Categoría 1 [20,000$]");
        System.out.println("Categoría 2 [15.000$]");
        System.out.println("Categoría 3 [10,000$]");
        System.out.println("Categoría 4 [7,500$]");
        System.out.print("Ingrese la categoría a la que pertenece el empleado: ");
        	categoria = oo.nextInt();
        System.out.print("Ingrese cuantas horas trabajo en el mes: ");
        	horas = oo.nextInt();
                
        switch(categoria) {
            case 1: 
                salario = horas * 20000.0;
                break;
            case 2:
                salario = horas * 15000.0;
                break;
            case 3:
                salario = horas * 10000.0;
                break;
            case 4:
                salario = horas * 7500.0;
                break;
            default:
                System.out.println("Error, esa opción no existe");
                return;
        }
        
        if(salario < 1000000) salario = salario + (salario * 0.15);
        
        salario = salario - (salario * 0.072);
        
        System.out.printf("El salario a pagar al trabajador es de: " + "$" + salario);
        
        oo.close();
        
        
    }
}
