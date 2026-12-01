package b6_08;

import java.util.Scanner;

public class B6_08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero entero positivo");
		Integer n = sc.nextInt();
		System.out.println("Dame otro numero entero positivo");
		Integer j = sc.nextInt();
		if (n > j) {
			for (int i = j + 1; i < n; i++) {
				System.out.println(i);
			}
		} else {
			for (int i = n + 1; i < j; i++) {
				System.out.println(i);
			}
		}
		sc.close();
	}
}