package b7_14;

import java.util.Scanner;

public class B7_14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero par de filas y el que quieras de columnas.");
		Integer filas = sc.nextInt();
		Integer columnas = sc.nextInt();
		for (int i = 0; i < filas; i++) {
			if (i<filas/2) {
				for (int j = 0; j < columnas; j++) {
					System.out.print("*");
				}
			} else {
				for (int j = 0; j < columnas; j++) {
					System.out.print("#");
				}
			}
			System.out.println();
		}
		sc.close();
	}
}