//Ejercicio20
//En un supermercado se hace una promoción, mediante la cual el cliente obtiene un descuento dependiendo de un número que se escoge al azar. Si el numero escogido es menor que 74 el descuento es del 15% sobre el total de la compra, si es mayor o igual a 74 el descuento es del 20%. //Obtener cuánto dinero se le descuenta.

import java.util.Scanner;

public class Ejercicio20
{
	public static void main(String args[])
	{
    
        Scanner sp = new Scanner(System.in);
        	double monto = 0;
		int num = 0;
		double descuento = 0;
		
		
        System.out.println("Ingrese el monto de la compra: ");
        monto = sp.nextDouble();
        System.out.println("Ingrese un numero: ");
        num = sp.nextInt();
        
        if(num < 74) {
            System.out.println("Felicidades, obtuvo un descuento del 15%!!!");
            descuento = monto * 0.15;
        } else {
           System.out.println("Felicidades, obtuvo un descuento del 20%!!!");
           descuento = monto * 0.20;
        }
        
        monto -= descuento;
        
        System.out.println("El descuento es de: $" + descuento);
        System.out.println("El monto con el descuento aplicado es de: $" + monto);
        
        sp.close();
        
    }
}