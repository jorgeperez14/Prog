package b6_03;

import java.util.Scanner;

public class B6_03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Integer suma = 0;
		for (int i = 1; i <= 10; i++) {
			System.out.println("Dame un número.");
			suma += sc.nextInt();
		}
		Double media = suma / 10.0;
		System.out.println(media);
		sc.close();
	}
}