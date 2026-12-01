package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio13 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("¿Está lloviendo?");
		Boolean lluvia=sc.nextBoolean();
		System.out.println("¿Has hecho las tareas?");
		Boolean tareas=sc.nextBoolean();
		System.out.println("¿Tienes que ir a la biblioteca?");
		Boolean biblioteca=sc.nextBoolean();
		if (biblioteca==true) {
			System.out.println("Puedes ir a la biblioteca.");
		}
		else if (tareas==true&lluvia==true) {
			System.out.println("Puedes salir a la calle.");
		}
		else {
			System.out.println("No puedes salir a la calle.");
		}
		sc.close();
		
}}
