package b3.b3_06;

import java.util.Scanner;

public class B4_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un año y un mes.");
		Integer a = sc.nextInt(), mes = sc.nextInt(), dias = null;
		if ((a % 4 == 0 & a % 100 != 0) || (a % 400 == 0)) {
			if (mes == 2) {
				dias = 29;
			} else if (mes % 2 != 0 | mes == 8 | mes == 10 | mes == 12) {
				dias = 31;
			} else {
				dias = 30;
			}
		} else {
			{
				if (mes == 2) {
					dias = 28;
				} else if (mes % 2 != 0 | mes == 8 | mes == 10 | mes == 12) {
					dias = 31;
				} else {
					dias = 30;
				}
			}
		}
		System.out.println("El mes " + mes + " del año " + a + " tiene " + dias + " dias.");
		sc.close();
	}
}
