package b3_05;

import java.util.Scanner;

public class B3_05 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dale una cantidad de segundos.");
		Integer s1=sc.nextInt();
		Integer m1=s1/60;
		Integer h1=m1/60;
		Integer s2=s1%60;
		Integer m2=m1%60;
		System.out.println(h1+"horas "+m2+" minutos "+s2+" segundos");

		sc.close();
}
}
