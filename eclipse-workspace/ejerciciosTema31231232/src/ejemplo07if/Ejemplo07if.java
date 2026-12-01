package ejemplo07if;

import java.util.Scanner;

public class Ejemplo07if {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Piedra, papel o tijeras.");
		String j1 = sc.next();
		System.out.println("Piedra, papel o tijeras.");
		String j2 = sc.next();
		if (j1.equalsIgnoreCase("piedra")) {
			if (j2.equalsIgnoreCase("tijera")) {
				System.out.println("Gana " + j1);
			} else if (j2.equalsIgnoreCase("papel")) {
				System.out.println("Gana " + j2);
			} else {
				System.out.println("Empate");
			}
		} else if (j1.equalsIgnoreCase("tijera")) {
			if (j2.equalsIgnoreCase("piedra")) {
				System.out.println("Gana " + j2);
			} else if (j2.equalsIgnoreCase("papel")) {
				System.out.println("Gana " + j1);
			} else {
				System.out.println("Empate");
			}
		} else if (j1.equalsIgnoreCase("papel")) {
			if (j2.equalsIgnoreCase("papel")) {
				System.out.println("Empate");
			} else if (j2.equalsIgnoreCase("tijeras")) {
				System.out.println("Gana " + j1);
			} else {
				System.out.println("Gana " + j1);
			}
		}

		sc.close();
	}
}
