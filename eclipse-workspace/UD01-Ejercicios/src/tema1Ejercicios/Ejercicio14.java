package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce tu nota del primer trimestre.");
		Integer t1=sc.nextInt();
		System.out.println("Introduce tu nota del segundo trimestre.");
		Integer t2=sc.nextInt();
		System.out.println("Introduce tu nota del tercer trimestre.");
		Integer t3=sc.nextInt();
		Integer tme=Math.round((t1+t2+t3)/3);
		Double tmd= Math.round(((t1+t2+t3)/3.0)*100.0)/100.0;
		System.out.println("La nota del boletín es "+tme+" y la del expediente es "+tmd+"." );
		sc.close();
		
}}
