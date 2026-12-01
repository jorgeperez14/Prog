	package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio12 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce la cantidad de manzanas que quieras en kilos.");
		Double m=sc.nextDouble();
		System.out.println("Introduce la cantidad de peras que quieras en kilos.");
		Double p=sc.nextDouble();
		Double m1=m*2.35;
		Double p1=p*1.95;
		
		System.out.println("El importe a pagar son "+m1+"€ por las manzanas "+ "y "+p1+"€ por las peras.");
		sc.close();
		
}}

