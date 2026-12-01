package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce tu nombre.");
		String n=sc.next();
		System.out.println("Introduce tu edad.");
		Byte edad=sc.nextByte();
		System.out.println("Hola "+ n +", tienes "+ edad+" años,¡que mayor eres!");
		sc.close();
}}
