package b3_01;

import java.util.Scanner;

public class B3_01 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un número decimal.");
		Long d1= Math.round(sc.nextDouble());
		System.out.println("El número es "+d1);
		sc.close();
}
}
