package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce tu edad.");
		Byte edad=sc.nextByte();
		if (edad>18) {
			;
			System.out.println("Eres mayor de edad.");
		}
		else {
			System.out.println("No eres mayor de edad.");
		}
		
		
		sc.close();
}}
