package b2_12;

import java.util.Scanner;

public class B2_12 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dime tu edad.");
		Byte e=sc.nextByte();
		if (e<18) {
			System.out.println("Tienes que pagar 6.50$");
		} else {
			System.out.println("Tienes que paagr 9.50$");
		}
		sc.close();
	}
}
