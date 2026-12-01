package ejemplo04if;

import java.util.Scanner;

public class Ejemplo04if {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un número decimal.");
		Double x = sc.nextDouble();
		if (x > -1 & x < 1 & x != 0) {
			System.out.println(x + " es un número casi 0.");
		} else {
			System.out.println(x + " no es un número casi 0.");
		}
		sc.close();
	}
}
