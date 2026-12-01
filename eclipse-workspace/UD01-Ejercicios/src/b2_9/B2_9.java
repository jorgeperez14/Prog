package b2_9;

import java.util.Scanner;

public class B2_9 {
		public static void main(String[] args) {
			Scanner sc= new Scanner(System.in);
			System.out.println("Dime el número de litros.");
			Integer l=sc.nextInt();
			System.out.println("Dime la capacidad de cada botella.");
			Integer b=sc.nextInt();
			Integer total= Math.floorDiv(l, b);
			System.out.println("Se pueden llenar un total de "+total+" botellas.");
			sc.close();
	}
}
