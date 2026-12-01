package tema1Ejercicios;
import java.util.Scanner;
public class Ejercicio3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime en qué año naciste");
		Integer anoActual=2026;
		Integer numero=sc.nextInt();
		numero= anoActual-numero;
		System.out.println("Tienes " + numero + " años.");
		sc.close();
	}
}
