package b3_04;
import java.util.*;
public class B3_04 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dale un valor a A");
		Double a = sc.nextDouble();
		System.out.println("Dale un valor a B");
		Double b = sc.nextDouble();
		System.out.println("Dale un valor a C");
		Double c = sc.nextDouble();
		System.out.println("Dale un valor a X");
		Double x = sc.nextDouble();
		Double y=a*x*x+b*x+c;
		System.out.println("El resultado de la ecuacion y=ax^2+bx+c es: "+y);
		sc.close();
}
}
