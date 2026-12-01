package b2_03;

import java.util.Scanner;

public class B3_03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero.");
		Double n1 = sc.nextDouble();
		System.out.println("Dame otro numero.");
		Double n2 = sc.nextDouble();
		System.out.println("A. SUMAR LOS NÚMEROS");
		System.out.println("B. RESTAR LOS NÚMEROS.");
		System.out.println("C. MULTIPLICAR LOS NÚMEROS.");
		System.out.println("D. DIVIDIR LOS NÚMEROS.");
		String eleccion = sc.next();
		switch (eleccion) {
		case "A":
			System.out.println(n1 + n2);
			break;
		case "B":
			System.out.println(n1 - n2);
			break;
		case "C":
			System.out.println(n1 * n2);
			break;
		case "D":
			System.out.println(n1 / n2);
			break;
		default:
			System.out.println("No has elegido bien, vuelve a ejecutar");
		}
		sc.close();
	}
}
