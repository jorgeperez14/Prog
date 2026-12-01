package b2_15;

import java.util.Scanner;

public class B2_15 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un numero entero.");
		Integer a = sc.nextInt();
		System.out.println("Dame otro numero entero.");
		Integer b = sc.nextInt();
		System.out.println("Dame otro numero entero.");
		Integer c = sc.nextInt();
		System.out.println("Esto es a + b * c y (a + b) * c ("+(a+b*c)+") y ("+((a+b)*c)+").");
		/*El resultado puede ser diferente porque se sabe que, como estamos en Z, sabemos que se cumple en general la propiedad asociativa y 
		* conmutativa por lo que también se cumple la propiedad distributiva y nos lleva a este resultado.*/
		sc.close();
}}
