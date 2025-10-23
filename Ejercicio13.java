//Ejercicio13
//Dados tres números que correspondan a los coeficientes A, B y C de la ecuación de segundo grado: A * X ^ 2 + B * X + C = 0. Calcular y desplegar el valor de las raíces reales. Se deberá desplegar un mensaje de error para el caso de raíces imaginarias y también si A=0, indicando que la ecuación no es cuadrática.

import java.util.Scanner;

public class Ejercicio13
{
	public static void main(String args[])
	{
    
        Scanner ec = new Scanner(System.in);
        int a = 0;
	int b = 0;
	int c = 0;
	double d = 0;
	double x = 0;
	double x1 = 0;
	double x2 = 0;
	
        System.out.print("Ingresa un numero para A: ");
        a = ec.nextInt();
        System.out.print("ingresa un valor para B: ");
        b = ec.nextInt();
        System.out.print("Ingresa un valor para C: ");
        c = ec.nextInt();
        
        if(a == 0) {
            System.out.println("Error, la ecuación no es cuadrática");
        } else {
            d = (b * b) - (4 * a *c);
            
            if(d < 0) {
                System.out.println("Error, las raíces son imaginarias");
            } else if(d == 0) {
                 x = -b / (2.0 * a);
                System.out.println("EL valor de la raíz real es de: " + x);
            } else {
                 x1 = (-b + Math.sqrt(d)) / (2 * a);
                 x2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("La ecuación tiene dos raíces reales: " + x1 + " y " + x2);
            }
            
        }
        
        ec.close();
        
    }
}