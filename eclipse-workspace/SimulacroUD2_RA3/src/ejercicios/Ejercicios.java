package ejercicios;

import java.util.Iterator;
import java.util.List;

import utiles.Utiles;

public class Ejercicios {
	public static Integer precioEntrada(Integer edad, String dia, Boolean socio) {
		System.out.println("Ejercicio 1");
		Integer precioFinal = socioEdad(edad, socio, precioDia(dia));
		return precioFinal;
	}

	private static Integer precioDia(String dia) {
		Integer aPagar = 0;
		switch (dia) {
		case "LUNES":
		case "JUEVES":
		case "MARTES":
		case "MIERCOLES":
			aPagar = 8;
			break;
		case "VIERNES":
			aPagar = 10;
			break;
		case "SABADO":
		case "DOMINGO":
			aPagar = 12;
			break;
		default:
			aPagar = -1;
			break;

		}

		return aPagar;
	}

	private static Integer socioEdad(Integer edad, Boolean socio, Integer aPagar) {
		Integer descuento = 0;
		if (12 < edad && edad < 65 && socio == true) {
			descuento = 2;
		}
		if (edad >= 65 && socio == true || edad < 12 && socio == true) {
			descuento = 5;
		}
		if (edad >= 65 && socio == false) {
			descuento = 3;
		}
		if (edad < 0) {
			return -1;
		}

		return aPagar - descuento;
	}

	public static void dibujarZ(Integer lado) {
		System.out.println("Ejercicio 2");
		for (int i = 0; i < lado; i++) { // i es el numero de filas

			for (int j = 0; j < lado; j++) { // j es el numero de columnas de cada fila
				if (i == 0 || i == lado - 1) {
					System.out.print("*"); // si estamos en la primera o la ultima fila, pinta asteriscos.
				} else if (i + j == lado - 1) { // si la suma de ambos es igual a la longitud del lado, pinta asteriscos
					System.out.print("*");
				} else if (i + j != lado - 1) { // si no se cumple la anterior condicion, pinta espacios
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

	public static Integer sumaPrimerosEspeciales(Integer inicio, Integer fin, Integer cantidad) {
		System.out.println("Ejercicio 3");
		Integer suma = 0;
		Integer cont = 0;
		if (inicio > fin || cantidad == 0 || cantidad < 0) {
			return 0;
		} else {
			for (int i = inicio; i <= fin && cont < cantidad; i++) {
				if (i == 1) {
					continue;
				} else if (Utiles.esPrimo(i) || Utiles.esPerfecto(i)) {
					suma += i;
					cont++;
				}
			}
		}
		if (cont == 0) {
			return 0;
		}

		return suma;
	}

	public static Integer factorialConSaltos(Integer numero, Integer salto) {
		System.out.println("Ejercicio 4");
		Integer res;
		if (numero <= 0) {
			return 1;
		} else {
			res = numero * factorialConSaltos(numero - salto, salto);
		}

		return res;
	}

	public static Integer contarPicos(List<Integer> alturas, Integer diferenciaMinima) {
		System.out.println("Ejercicio 5");
		Integer res = 0;
		if (alturas.size() < 3) {
			return res;
		}
		for (int i = 0; i < alturas.size(); i++) {
			if (i < alturas.size() - 2) {
				Integer n1 = alturas.get(i);
				Integer n2 = alturas.get(i + 1);
				Integer n3 = alturas.get(i + 2);
				if (n1 + diferenciaMinima <= n2 && n2 - diferenciaMinima >= n3) {
					res++;
				}
			}

		}
		return res;
	}

	public static Integer primeraPosicionSumaCifras(List<Integer> numeros, Integer sumaObjetivo) {
		System.out.println("Ejercicio 6");

		if (numeros.size() == 0) {
			return -1;
		}
		Integer pos = sumasDeCifras(numeros, sumaObjetivo);
		if (pos >= 0) {
			return pos;
		}
		return -1;
	}

	private static Integer sumasDeCifras(List<Integer> numeros, Integer sumaObjetivo) {
		Integer res = 0;
		for (int i = 0; i < numeros.size(); i++) {
			res = i;
			Integer n = numeros.get(i);
			Integer suma = 0;
			System.out.println("Esto es " + n);
			if (n == 0) {
				return res;
			}
			calculadorDeCifras(sumaObjetivo, res, n, suma);
			if (sumaObjetivo == suma) {
				return res;
			}
		}
		return res;
	}

	private static Integer calculadorDeCifras(Integer sumaObjetivo, Integer res, Integer n, Integer suma) {
		while (n % 10 != 0) {
			Integer cifra = n - ((n / 10) * 10);
			suma += cifra;

			n = n / 10;
			if (n % 10 == 0) {
				suma += n;
			}

		}
		return suma;
	}

	public static Integer countNonOverlappingPairs(List<Integer> numbers) {
		System.out.println("Exercise 7");
		Integer res = 0;
		for (int i = 0; i < numbers.size() - 1; i++) {
			Integer suma = 0;
			Integer number1 = numbers.get(i);
			Integer number2 = numbers.get(i + 1);
			suma = number1 + number2;
			if (suma % 5 == 0) {
				res++;
				i++;
			}

		}
		return res;
	}

}
