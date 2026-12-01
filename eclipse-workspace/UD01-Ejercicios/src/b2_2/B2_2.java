package b2_2;

import java.util.Scanner;

public class B2_2 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un numero de segundos.");
		Integer s=sc.nextInt();
		Double m= (double) s/60;
		Double h= m/60;
		Double min= h*60;
		Double sec=min*60;
		System.out.println("Esos segundos son: "+m+" minutos y "+h+ " horas.");
		sc.close();
}
}
