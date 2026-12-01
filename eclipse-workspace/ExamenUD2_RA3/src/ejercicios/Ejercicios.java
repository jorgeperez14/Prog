package ejercicios;

import java.util.List;

public class Ejercicios {
	// EJERCICIO 1
	public static String clasificarTriangulo(Integer a, Integer b, Integer c) {
		String res = "";
		Integer mayor = 0;
		Integer menor1 = 0;
		Integer menor2 = 0;
		if (a > b && a > c) {
			mayor = a;
			menor1 = b;
			menor2 = c;
		} else if (b > a && b > c) {
			mayor = b;
			menor1 = a;
			menor2 = c;
		} else if (c > b && c > a) {
			mayor = c;
			menor1 = b;
			menor2 = a;
		} else if ((a == c) && (a == b)) {
			mayor = 1000;
			menor1 = 900;
			menor2 = 1800;
		}
		if (menor1 + menor2 > mayor) {
			if (mayor * mayor == menor1 * menor1 + menor2 * menor2) {
				res = "RECTÁNGULO";
			} else if ((a == c) && (a == b)) {
				res = "EQUILATERO";
			} else if (a == b || a == c || b == c) {
				res = "ISOSCELES";
			} else if ((a != b && a != c) && b != c) {
				res = "ESCALENO";
			}
		} else {
			res = "INVALIDO";
		}
		return res;
	}

	// EJERCICIO 2
	public static void trianguloAlterno(Integer n) {
		if (n != 0) {
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					if (((i % 2 == 0 && j % 2 == 0) || (i % 2 != 0 && j % 2 != 0)) && j <= i) { // si la fila es par y
																								// la columna es par o
																								// si la columna es
																								// impar y la fila es
																								// impar y j es mayor o
																								// igual que i, imprime
																								// 1
						System.out.print("1");
					} else if (((i % 2 == 0 && j % 2 != 0) || (i % 2 != 0 && j % 2 == 0)) && j <= i) {// si la fila es
																										// par y la
																										// columna es
																										// impar o si la
																										// columna es
																										// par y la
																										// fila es impar
																										// y j es mayor
																										// o igual que
																										// i, imprime 0
						System.out.print("0");
					} else {
						System.out.print(" "); // en cualquier otro caso, imprime un espacio
					}

				}
				System.out.println("");
			}
		} else {
			System.out.println();
		}
	}

	// EJERCICIO 3
	public static Integer primeroConDivisores(Integer inicio, Integer fin, Integer minimoDivisores) {
		Integer res = 0;
		if (inicio <= fin && minimoDivisores > 0) {
			for (int i = inicio; i <= fin; i++) {
				Integer cont = 0;
				for (int j = 1; j < i; j++) {
					if (i % j == 0) {
						cont++;
						if (minimoDivisores == cont) {
							res = i;
							return res;
						}
					}
				}
			}
		} else {
			res = -1;
		}
		return res;
	}

	// EJERCICIO 4
	public static Integer tribonacci(Integer pos) {
		Integer res = 0; // Inicializo el resultado
		if (pos == 0) { // Si la posicion es 0, devuelvo el primer numero que es 0.
			res = 0;
		} else if (pos == 1) { // Si la posicion es 1, devuelvo el segundo numero que es 1.
			res = 1;
		} else if (pos == 2) { // Si la posicion es 2, devuelvo el tercer numero que es 1.
			res = 1;
		} else {
			res = tribonacci(pos - 1) + tribonacci(pos - 2) + tribonacci(pos - 3);
		} // En cualquier otro caso, llamo a la funcion de nuevo para tomar en cuenta los
			// tres anteriores numeros, recursivamente.
		return res;
	}

	// EJERCICIO 5
	public static Boolean esCasiCreciente(List<Integer> datos) {
		Boolean res = true;
		Integer rupturas = 0;
		if (datos.size() != 0 || datos.size() == 1) {
			for (int i = 0; i < datos.size() - 1; i++) {
				Integer actual = datos.get(i);
				Integer siguiente = datos.get(i + 1);
				if (actual >= siguiente) {
					rupturas++;
					if (rupturas == 2) {
						res = false;
						break;
					}
				}
			}
		}
		return res;
	}

	// EJERCICIO 6
	public static Integer primeraVentanaObjetivo(List<Integer> ventas, Integer longitud, Integer objetivo) {
		Integer res = -1;
		for (int i = 0; i < ventas.size() - longitud; i++) {
			Integer suma = 0;
			for (int j = i; j < i + longitud; j++) {
				Integer n = ventas.get(j);
				suma += n;

			}
			if (suma.equals(objetivo)) {
				res = i;
				break;
			}

		}

		return res;

	}

	// EXERCISE 7
	public static Boolean alternatesEvenOdd(List<Integer> numbers) {
		Boolean res = true;
		if (numbers.size() == 1 || numbers.size() == 0) {
			return res;
		} else {
			for (int i = 0; i < numbers.size() - 1; i++) {
				if ((numbers.get(i) % 2 == 0 && numbers.get(i + 1) % 2 == 0)
						|| (numbers.get(i) % 2 != 0 && numbers.get(i + 1) % 2 != 0)) {
					return res = false;
				}
			}
		}
		return res;
	}
}
