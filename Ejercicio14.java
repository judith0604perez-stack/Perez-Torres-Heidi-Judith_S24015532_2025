//Ejercicio14
//En un concesionario de vehículos, se pagan las comisiones a los vendedores según el valor de la venta (ver tabla). Al final del mes se desea saber ¿Cuánto ganó un vendedor en total por todas las comisiones, si se sabe que hizo 4 ventas?
//Valor de Venta Comisión para el Vendedor
//• Hasta 10.000.000 2%
//• Más de 10 y Menos de 15 
//Millones 4%
//• Más de 15 millones 10%

import java.util.Scanner;

public class Ejercicio14
{
	public static void main(String args[])
	{
    
        Scanner cv = new Scanner(System.in);
        double totalComision = 0;
        double totalVentas = 0;
	double venta1 = 0;
	double comision1 = 0;
	double venta2 = 0;
	double comision2 = 0;
	double venta3 = 0;
	double comision3 = 0;
	double venta4 = 0;
	double comision4 = 0;

        System.out.println("=====Calcular comisión=====");

        System.out.println("Ingrese el valor de la primera venta: ");
        	venta1 = cv.nextDouble();
        if(venta1 <= 10000000) comision1 = venta1 * 0.02;
        else if(venta1 > 10000000 && venta1 < 15000000) comision1 = venta1 * 0.04;
        else comision1 = venta1 * 0.10;
        
        System.out.println("Comision de esta venta: " + comision1);
        totalComision += comision1;
        totalVentas += venta1;

        System.out.print("Ingrese el valor de la segunda venta: ");
        venta2 = cv.nextDouble();
        if(venta2 <= 10000000) comision2 = venta2 * 0.02;
        else if(venta2 > 10000000 && venta2 < 15000000) comision2 = venta2 * 0.04;
        else comision2 = venta2 * 0.10;
        
        System.out.println("Comision de esta venta: " + comision2);
        totalComision += comision2;
        totalVentas += venta2;

        System.out.print("Ingrese el valor de la tercera venta: ");
        venta3 = cv.nextDouble();
        if(venta3 <= 10000000) comision3 = venta3 * 0.02;
        else if(venta3 > 10000000 && venta3 < 15000000) comision3 = venta3 * 0.04;
        else comision3 = venta3 * 0.10;
        
        System.out.println("Comision de esta venta: " + comision3);
        totalComision += comision3;
        totalVentas += venta3;

        System.out.print("Ingrese el valor de la cuarta venta: ");
        venta4 = cv.nextDouble();
         if(venta4 <= 10000000) comision4 = venta4 * 0.02;
        else if(venta4 > 10000000 && venta4 < 15000000) comision4 = venta4 * 0.04;
        else comision4 = venta4 * 0.10;
        
        System.out.println("Comision de esta venta: " + comision4);
        totalComision += comision4;
        totalVentas += venta4;

        System.out.println("=============================================");
        System.out.println("Total de las ventas: " + totalVentas);
        System.out.println("Comision total: " + totalComision);

        cv.close();
    }
}



