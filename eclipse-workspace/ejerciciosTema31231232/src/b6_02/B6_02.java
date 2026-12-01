package b6_02;

import java.util.Scanner;

public class B6_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero.");
		Integer n = sc.nextInt();
		Integer j = 0;
		for (int i = 1; i <= n; i++) {
			if (i % 3 == 0) {
				j += 1;
			}
		}
		System.out.println(j);
		sc.close();
	}
}
