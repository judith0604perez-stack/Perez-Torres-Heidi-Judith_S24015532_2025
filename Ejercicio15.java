//Ejercicio15
//En una universidad se ha variado el sistema de calificaciones, por tanto se requiere un programa que indique la valoración en letras cuando se tiene la nota en números, siguiendo la tabla mostrada a continuación:
//Nota Numérica Valoración en letras
//0.0 – 1.0 P (Pésimo)
//1.1 – 2.0 M (Mal)
//2.1 – 2.9 R (Regular)
//3.0 – 4.0 B (Bien)
//4.1 – 5.0 E (Excelente)

import java.util.Scanner;

public class Ejercicio15
{
	public static void main(String args[])
	{
        
        Scanner uc = new Scanner(System.in);
		double calificacion = 0;
		char calificacionLetra = 'x';
        System.out.print("Ingresa la calificacion: ");
        calificacion = uc.nextDouble();
        
        if(calificacion <= 1.0) calificacionLetra = 'P';
        else if(calificacion <= 2.0) calificacionLetra = 'M';
        else if(calificacion <= 2.9) calificacionLetra = 'R';
        else if(calificacion <= 4.0) calificacionLetra = 'B';
        else if(calificacion <= 5.0) calificacionLetra = 'E';
        
        System.out.println("La calificacion es: " + calificacion + " que corresponde a: " + calificacionLetra);
        
        uc.close();
        
    }
}