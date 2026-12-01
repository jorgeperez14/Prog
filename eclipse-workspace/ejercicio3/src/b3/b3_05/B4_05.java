package b3_05;

import java.util.*;

public class B4_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime la distancia a recorrer en km y el número de dias de la estancia.");
		Integer d = sc.nextInt();
		Integer dias = sc.nextInt();
		Double billete = 2.5 * d;
		if (dias > 7 && d > 800) {
			billete *= 0.7;
		}
		sc.close();
	}
}
