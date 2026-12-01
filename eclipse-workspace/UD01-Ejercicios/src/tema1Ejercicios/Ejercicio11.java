package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio11 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce un número de pesetas.");
		Double n=sc.nextDouble();
		Double n1=n/166;
		System.out.println(n+" pesetas son "+ n1 + " euros.");
		sc.close();
		
}}

