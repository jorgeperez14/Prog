package b7_17;

import java.util.Scanner;

public class B7_17 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero par de filas y el que quieras de columnas.");
		Integer n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (j <= i) {
					System.out.print(j + 1);
				} else {
					System.out.print("");
				}
			}

			System.out.println();
		}
		sc.close();
	}
}
