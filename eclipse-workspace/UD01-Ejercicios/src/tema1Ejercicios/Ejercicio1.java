package tema1Ejercicios;
import java.util.Scanner;
public class Ejercicio1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double numero;
		System.out.println("Escribe un número");
		numero = sc.nextDouble();
		System.out.println("Ha escrito " + numero);
		sc.close();
	}
}
