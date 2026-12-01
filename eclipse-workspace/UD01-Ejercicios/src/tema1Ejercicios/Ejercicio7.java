package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce tu nombre.");
		String nombre=sc.next();
		System.out.println("Introduce el nombre de tu calle.");
		String calle=sc.next();
		System.out.println("Introduce tu número de teléfono.");
		Integer num=sc.nextInt();
		System.out.println("Nombre: "+nombre);
		System.out.println("Dirección: Calle "+calle);
		System.out.println("Teléfono: "+num);

		sc.close();
}}
