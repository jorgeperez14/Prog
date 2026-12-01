package tema1Ejercicios;
import java.util.Scanner;
public class Ejercicio2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime tu edad");
		Byte numero=sc.nextByte();
		numero= ++numero;
		System.out.println("El año que viene tendrás " + numero + " años.");
		sc.close();
	}
}
