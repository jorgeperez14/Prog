package b2_13;

import java.util.Scanner;

public class B2_13 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dime una cantidad de dinero.");
		double d=sc.nextDouble();
		Integer din= (int) d;
		double parteDecimal= din-d;
		int red=(int)Math.round(parteDecimal * 100);
		if (parteDecimal==100) {
			din+=1;
			parteDecimal=0;
		}
		System.out.println("La parte entera es "+din+ " y la decimal es "+ red);
		sc.close();
	}
	
}
