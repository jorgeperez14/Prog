package b7_rf;

import java.util.Scanner;

public class B7_RF {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero de niveles.");
		Integer n = sc.nextInt();
		Boolean x = true;
		do {
			for (int i = n - 1; i >= 0; i--) {
				for (int j = 0; j < 2 * n - 1; j++) {
					if (j >= (n - i - 1) && j <= (n - 1 + i)) {
						System.out.print("*");
					} else {
						System.out.print(" ");
					}
				}
				System.out.println();
			}

			for (int i = 1; i < n; i++) {
				for (int j = 0; j < 2 * n - 1; j++) {
					if (j >= (n - i - 1) && j <= (n - 1 + i)) {
						System.out.print("*");
					} else {
						System.out.print(" ");
					}
				}
				System.out.println();
			}
			System.out.println("A. CONTINUAR");
			System.out.println("B. SALIR");
			String ans = sc.next();
			if (ans.equalsIgnoreCase("A")) {
				x=true;
			} else if (ans.equalsIgnoreCase("B")) {
				x = false;
			} else {
				System.out.println("Escribe una respuesta válida.");
			}
		} while (x);
		System.out.println("Has salido");
		sc.close();
	}
}
