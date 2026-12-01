package tema1Ejercicios;

import java.util.Scanner;

public class Ejercicio6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un número.");
		Double numero1=sc.nextDouble();
		System.out.println("Dame otro número.");
		Double numero2=sc.nextDouble();
		Double suma=numero1+numero2;
		System.out.println("Esto es n1+n2 "+suma);
		Double resta1=numero1-numero2;
		System.out.println("Esto es n1-n2 "+resta1);
		Double m1=numero1*numero2;
		System.out.println("Esto es n1*n2 "+m1);
		Double d1=numero1/numero2;
		System.out.println("Esto es n1/n2 "+d1);
		Double d2=numero2/numero1;
		System.out.println("Esto es n2/n1 "+d2);
		Double r2=numero2-numero1;
		System.out.println("Esto es n2-n1 "+r2);



		sc.close();
}}
