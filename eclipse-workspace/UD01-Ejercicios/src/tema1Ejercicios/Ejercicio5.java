package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce un radio.");
		Double radio=sc.nextDouble();
		Double longitud=2*Math.PI*radio;
		Double area=(longitud/2)*radio;
		System.out.println("La longitud es "+longitud+"cm y el área es "+area+"cm.");
		sc.close();
		
}}
