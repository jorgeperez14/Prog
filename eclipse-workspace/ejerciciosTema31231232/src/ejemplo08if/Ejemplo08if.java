package ejemplo08if;

import java.util.Scanner;

public class Ejemplo08if {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame 3 números enteros.	");
		Integer a = sc.nextInt();
		Integer b = sc.nextInt();
		Integer c = sc.nextInt();
		if ((a+b)==c) {
			System.out.println(a+" + "+b+" sumados son "+c);
		} else if((a+c)==b) {
			System.out.println(a+" + "+c+" sumados son "+b);
		}else if((b+c)==a) {
			System.out.println(c+" + "+b+" sumados son "+a);
		}else {
			System.out.println("Entre estos tres números, si sumas dos de ellos, no da como resultado ninguno de este conjunto.");
		}
		sc.close();
	}
}
