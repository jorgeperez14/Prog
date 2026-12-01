package b7_05;

import java.util.Scanner;

public class B7_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero de filas y columnas.");
		Integer n = sc.nextInt();

		for (int i = n - 1; i >= 0; i--) {
			for (int j = 0; j < n; j++) {
				if (j >= i) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

		sc.close();
	}
}