package b2_10;
import java.util.*;
public class B2_10 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dime un año.");
		Integer ano=sc.nextInt();
		if (ano%400==0) {
			System.out.println("El año "+ano+" es bisiesto.");
		}
		else if (ano%4==0&ano%100!=0) {
			System.out.println("El año "+ ano+" es bisiesto.");
		}
		else {
			System.out.println("El año "+ ano +" no es bisiesto");
		}
		sc.close();
	}
}
