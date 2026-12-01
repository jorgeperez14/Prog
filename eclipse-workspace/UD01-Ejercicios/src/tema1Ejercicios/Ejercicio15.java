package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Double IVA=0.21;
		System.out.println("Introduce un precio.");
		Double precio=sc.nextDouble();
		Double precioIVA=(1+IVA)*precio;
		System.out.println("El precio con IVA es de "+ precioIVA+" euros.");
		sc.close();
}}
