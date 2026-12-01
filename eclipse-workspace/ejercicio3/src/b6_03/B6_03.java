package b6_03;

import java.util.Scanner;

public class B6_03 {
	public static void main(String[] args) {
		final Integer NUM_LECTURAS=5;
		Scanner sc = new Scanner(System.in);
		Double suma = 0.0;
		for (int i = 1; i <= NUM_LECTURAS; i++) {
			System.out.println("Dame un número.");
			suma += sc.nextInt();
		}
		Double media = suma / NUM_LECTURAS;
		System.out.println(media);
		sc.close();
	}
}