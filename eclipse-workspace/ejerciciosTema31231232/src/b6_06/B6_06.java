package b6_06;

import java.util.Scanner;

public class B6_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Integer calif = 0;
		Integer j = 1;
		for (int i = 1; i <= 5; i++) {
			System.out.println("Dame un número.");
			calif += sc.nextInt();
			if (calif < 5) {
				j += 1;
			}
		}
		System.out.println("Hay " + j + " suspensos.");
		sc.close();
	}
}
