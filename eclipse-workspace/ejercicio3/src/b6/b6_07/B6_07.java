package b6_07;

import java.util.Scanner;

public class B6_07 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero entero positivo");
		Integer n = sc.nextInt();
		Integer j = 0;
		Boolean u= false;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				j += 1;

				if (j == 2) {
					u=true;
				} else {
					u=false;
				}
			}
		}
		System.out.println(u);
		sc.close();
	}
}
