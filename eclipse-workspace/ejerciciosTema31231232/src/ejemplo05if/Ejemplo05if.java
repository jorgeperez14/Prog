package ejemplo05if;

import java.util.Scanner;

public class Ejemplo05if {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dale un valor a A");
		Double a = sc.nextDouble();
		System.out.println("Dale un valor a B");
		Double b = sc.nextDouble();
		System.out.println("Dale un valor a C");
		Double c = sc.nextDouble();
		if ((b * b - 4 * a * c) < 0) {
			System.out.println("El resultado de la ecuacion ax^2+bx+c=0 es imaginario.");
		} else {
			System.out.println("El resultado de la ecuacion ax^2+bx+c=0 es: "
					+ ((-b + Math.sqrt((b * b - 4 * a * c))) / (2*a)) + " y " + (-b - Math.sqrt((b * b - 4 * a * c))) / (2*a));
		}

		sc.close();
	}
}
