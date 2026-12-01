package b2_04;

import java.util.Scanner;

public class B3_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero del 1 al 6 en letra mayúscula.");
		String n1= sc.next();
		System.out.println("Dame otro numero del 1 al 6 en letra mayúscula.");
		String n2= sc.next();
		Integer n1Real = null;
		Integer n2Real = null;
		switch (n1) {
		case "UNO":
			n1Real=1;
			break;
		case "DOS":
			n1Real=2;
			break;
		case "TRES":
			n1Real=3;
			break;
		case "CUATRO":
			n1Real=4;
			break;
		case "CINCO":
			n1Real=5;
			break;
		case "SEIS":
			n1Real=6;
			break;
		}
		switch (n2) {
		case "UNO":
			n2Real=1;
			break;
		case "DOS":
			n2Real=2;
			break;
		case "TRES":
			n2Real=3;
			break;
		case "CUATRO":
			n2Real=4;
			break;
		case "CINCO":
			n2Real=5;
			break;
		case "SEIS":
			n2Real=6;
			break;
		}
		System.out.println("Esta es la suma:"+(n1Real+n2Real));
		sc.close();
	}
}
