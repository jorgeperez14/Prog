package b7_10;

import java.util.Scanner;

public class B7_10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero de filas y columnas.");
		Integer filas = sc.nextInt();
		Integer columnas = sc.nextInt();
		for (int i = 0; i < filas; i++) {
			if (i % 2 != 0) {
				for (int j = 0; j < columnas; j++) {
					System.out.print("#");
				}
			} else {
				for (int j = 0; j < columnas; j++) {
					System.out.print("*");
				}
			}
			System.out.println();
		}
		sc.close();
	}
}
