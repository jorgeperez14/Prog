package b6_05;

import java.util.Scanner;

public class B6_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero");
		Integer n =sc.nextInt();
		Integer fact=1;
		for (int i = 1; i <=n ; i++) {
			fact*=i;
		}
		System.out.println(fact);
		sc.close();
	}
}
