package b7_15;

import java.util.Scanner;

public class B7_15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero par de filas y de columnas.");
		Integer filas = sc.nextInt();
		Integer columnas = sc.nextInt();
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				if (j==i) {
					System.out.print("#");
				} else {
					System.out.print("*");
				}
			}
			System.out.println();
		}
		sc.close();
	}
}
