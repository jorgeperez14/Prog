package b7_09;

import java.util.Scanner;

public class B7_09 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero de niveles.");
		Integer n = sc.nextInt();

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < 2 * n - 1; j++) {
				if (j >= (n - i - 1) && j <= (n - 1 + i)) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		for (int i = n-2; i >=0; i--) {
			for (int j = 0; j < 2 * n - 1; j++) {
				if (j >= (n - i - 1) && j <= (n - 1 + i)) {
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