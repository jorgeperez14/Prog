package b3_04;

import java.util.Scanner;

public class B4_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Integer num1 = (int) (Math.random() * 99) + 1;
		Integer num2 = (int) (Math.random() * 99) + 1;
		System.out.print("¿Cuánto es " + num1 + " + " + num2 + "? ");
		Integer respuesta = sc.nextInt();
		Integer sumaCorrecta = num1 + num2;
		if (respuesta == sumaCorrecta) {
			System.out.println("Correcto");
		} else {
			System.out.println("Incorrecto. El resultado correcto era: " + sumaCorrecta);
		}
		sc.close();
	}
}
