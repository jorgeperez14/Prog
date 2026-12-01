package b2_5;

import java.util.Scanner;

public class B2_5 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un número real.");
		Double r=sc.nextDouble();
		Double abs= Math.abs(r);
		Double sqr= Math.sqrt(r);
		System.out.println("El valor absoluto es "+abs+" y la raíz cuadrada es "+sqr);
		sc.close();
}
}
