//Ejercicio7
//Una tienda ofrece un descuento del 15% sobre el total de la compra y un cliente desea saber cuánto deberá pagar finalmente por su compra.

import java.util.Scanner;
class Ejercicio7
{
	public static void main(String args[])
	{
	Scanner ds = new Scanner(System.in);
	double venta=0;
	double total=0;
	double descuento=15;
	
	System.out.println("Ingresa el monto de venta: ");
	venta=ds.nextDouble();
	 total = venta-(venta*0.15);

	System.out.println("El total de la compra es:");
		System.out.println("Precio inicial:  " + venta);
		System.out.println("Descuento:  " + descuento);
		System.out.println("Precio total (con descuento):  " + total);
		
	}
}

