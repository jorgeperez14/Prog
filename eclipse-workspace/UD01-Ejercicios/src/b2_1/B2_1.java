package b2_1;
import java.util.*;
public class B2_1 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame una base en metros.");
		Double b=sc.nextDouble();
		System.out.println("Dame una altura en metros.");
		Double a=sc.nextDouble();
		Double area=a*b;
		Double p=2*a+2*b;
		System.out.println("El perímetro es "+p+"m y el área es "+area+"m.");
		sc.close();
	}
}
