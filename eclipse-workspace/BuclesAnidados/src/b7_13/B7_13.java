package b7_13;

import java.util.Scanner;

public class B7_13 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero de filas y columnas PAR.");
		Integer filas = sc.nextInt();
		Integer columnas = sc.nextInt();
		for (int i = 0; i < filas; i++) {
				for (int j = 0; j < columnas; j++) {
					if (j <columnas/2) {
						System.out.print("*");
					} else {
						System.out.print("#");
					}
				}
			System.out.println();
		}
		sc.close();
	}
}
