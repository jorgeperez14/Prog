package ejemplo06if;

import java.util.Scanner;

public class Ejemplo06if {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce un numero del 0 al 99999");
		Integer x = sc.nextInt();
		if (x<10) {
			System.out.println(x +" tiene 1 digito.");
		}else if (x<100) {
			System.out.println(x +" tiene 2 digitos.");
		}else if (x<1000) {
			System.out.println(x +" tiene 3 digitos.");
		}else if (x<10000) {
			System.out.println(x +" tiene 4 digitos.");
		}else if (x<100000) {
			System.out.println(x +" tiene 5 digitos.");
		}
		
		sc.close();
	}
}
