package b7_18;

import java.util.Scanner;

public class B7_18 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero de niveles.");
		Integer n = sc.nextInt();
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
		sc.close();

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
	}
}