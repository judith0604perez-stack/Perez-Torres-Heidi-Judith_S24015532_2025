//Ejercicio11
//Elabore un programa que lea tres valores diferentes y determine el mayor, el menor y el promedio, o en su caso si son iguales.

import java.util.Scanner;
public class Ejercicio11
{
	public static void main(String[] args)
	{
    
        Scanner mm = new Scanner(System.in);
	int mayor = 0;
	int menor = 0;
        int num1 = 0;
	int num2 = 0;
	int num3 = 0;
	double promedio = 0;

        System.out.print("Ingresa el primer numero: ");
        num1 = mm.nextInt();
        System.out.print("Ingresa el segundo numero: ");
        num2 = mm.nextInt();
        System.out.print("Ingresa el tercer numero: ");
        num3 = mm.nextInt();
        
        promedio = (num1 + num2 + num3) / 3;
	if(num1 == num2 && num2 == num3)
	{
	System.out.println("Los tres numeros son iguales");
    	} 
	else 
	{
    		mayor = num1;
		menor = num1;
	    
	        if(num2 > mayor)
		{
		mayor = num2;
    	    else if(num3 > mayor){
		mayor = num3;
	    
    	    if(num2 < menor){
		menor = num2;
    	    else if(num3 < menor)
		{
		menor = num3;
	    
	        System.out.println("El numero mayor es: " + mayor);
    	    System.out.println("El numero menor es: " + menor);
	    
	}    
    }
}