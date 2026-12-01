package test;

import java.util.List;

import ejercicios.Ejercicios;

public class TestEjercicios {
	public static void main(String[] args) {
		System.out.println(Ejercicios.precioEntrada(10, "SABADO", true));
		System.out.println(Ejercicios.precioEntrada(35, "LUNES", false));
		System.out.println(Ejercicios.precioEntrada(66, "VIERNES", true));
		System.out.println(Ejercicios.precioEntrada(-1, "LUNES", false));

		Ejercicios.dibujarZ(5);

		System.out.println(Ejercicios.sumaPrimerosEspeciales(1, 10, 3));
		System.out.println(Ejercicios.sumaPrimerosEspeciales(1, 10, 5));
		System.out.println(Ejercicios.sumaPrimerosEspeciales(8, 15, 2));

		System.out.println(Ejercicios.factorialConSaltos(7, 2));

		System.out.println(Ejercicios.contarPicos(List.of(2, 5, 1, 6, 3, 9, 7), 2));
		System.out.println(Ejercicios.contarPicos(List.of(2, 5, 4, 7, 4), 3));

		System.out.println(Ejercicios.primeraPosicionSumaCifras(List.of(42, 153, 85, 29), 9));
		System.out.println(Ejercicios.primeraPosicionSumaCifras(List.of(42, 153, 85, 29), 13));
		System.out.println(Ejercicios.primeraPosicionSumaCifras(List.of(0, 31), 0));
		System.out.println(Ejercicios.primeraPosicionSumaCifras(List.of(42, 153), 18));

		System.out.println(Ejercicios.countNonOverlappingPairs(List.of(2, 3, 2, 8, 7)));
		System.out.println(Ejercicios.countNonOverlappingPairs(List.of(1, 2, 3)));
		System.out.println(Ejercicios.countNonOverlappingPairs(List.of(1, 1, 1)));
	}
}
