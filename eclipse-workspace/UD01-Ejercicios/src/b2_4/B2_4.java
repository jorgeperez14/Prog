package b2_4;

import java.util.Scanner;

public class B2_4 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un número real.");
		Double i=sc.nextDouble();
		Double inf= Math.floor(i);
		Double sup= Math.ceil(i);
		Long red= Math.round(i);
		System.out.println("Los redondeos son: hacia abajo "+inf+", hacia arriba "+sup+" y hacia lo más cercano "+red);
		sc.close();
}
}
