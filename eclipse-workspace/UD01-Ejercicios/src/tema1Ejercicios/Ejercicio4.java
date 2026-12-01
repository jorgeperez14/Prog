package tema1Ejercicios;
import java.util.Scanner;
public class Ejercicio4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime una nota del uno al diez.");
		Double nota1=sc.nextDouble();
		System.out.println("Dime otra nota más del uno al diez.");
		Double nota2=sc.nextDouble();
		Double media= (nota1 + nota2)/2;
		System.out.println("Tu nota media es "+media);
		sc.close();
		
	}}