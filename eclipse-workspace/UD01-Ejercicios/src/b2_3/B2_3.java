package b2_3;

import java.util.*;

public class B2_3 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un precio inical.");
		Double desc=0.15;
		Double iva=0.21;
		Double p=sc.nextDouble();
		Double p2=(1+iva-desc)*p;
		Long p3 = Math.round(p2);
		System.out.println("El precio es "+ p3);
		sc.close();
}}
