package b3_03;

import java.util.Scanner;

public class B3_3 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un numero entero");
		Integer num1 = sc.nextInt();
		System.out.println("Dame otro numero entero");
		Integer num2 = sc.nextInt();
		Integer mod=num2-(num1%num2);
		System.out.println("Hay que sumar "+mod);
		sc.close();
}
}
