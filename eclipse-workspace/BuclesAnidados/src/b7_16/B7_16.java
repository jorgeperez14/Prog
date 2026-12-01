package b7_16;

import java.util.Scanner;

public class B7_16 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero par de filas y el que quieras de columnas.");
		Integer n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			if (i < n / 2) {
				for (int j = 0; j < n; j++) {
					if (j < n / 2) {
						if (j == i) {
							System.out.print("#");
						} else {
							System.out.print(".");
						}
					} else {
						if (j + i == n - 1) {
							System.out.print("#");
						} else {
							System.out.print(".");
						}
					}
				}
			} else {
				for (int j = 0; j < n; j++) {
					if (j < n / 2) {
						if (j + i == n - 1) {
							System.out.print("#");
						} else {
							System.out.print(".");
						}
					} else {
						if (j == i) {
							System.out.print("#");
						} else {
							System.out.print(".");
						}
					}
				}
			}
			System.out.println();
		}
		sc.close();
	}
}
