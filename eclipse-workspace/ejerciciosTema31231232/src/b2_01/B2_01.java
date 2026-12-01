package b2_01;

import java.util.Scanner;

public class B2_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame una nota del 0 al 10.");
		Integer n = sc.nextInt();
		switch (n) {
		case 0, 1, 2, 3, 4:
			System.out.println("Insuficiente");
			break;
			
		case 5:
			System.out.println("Suficiente");
			break;

		case 6:
			System.out.println("Bien");
			break;
			
		case 7, 8:
			System.out.println("Notable");
			break;
			
		case 9, 10:
			System.out.println("Sobresaliente");
			break;

		default:
			System.out.println("Resetea el programa y dame una nota.");
			break;
		}

		sc.close();
	}
}
