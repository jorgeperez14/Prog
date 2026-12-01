package b3_02;

import java.util.Scanner;

public class B4_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce un número: ");
		Integer numero = sc.nextInt();
		Integer absoluto = (numero < 0) ? -numero : numero;
		System.out.println("El valor absoluto es: " + absoluto);
		sc.close();
	}
}