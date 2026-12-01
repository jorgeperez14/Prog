package list;

import java.util.*;

public class Listas {
	public static void main(String[] args) {
		List<Integer> lis = new ArrayList<>();
		lis.add(7);
		lis.add(11);
		lis.add(4);
		lis.add(6);
		System.out.println(lis);
		System.out.println(hacerSuma(lis));
		System.out.println(esPrimo(lis));
		System.out.println(esPerfecto(lis));

	}

	public static Integer hacerSuma(List<Integer> lis) {
		int suma = 0;
		for (int i = 0; i < lis.size(); i++) {
			suma += lis.get(i);
		}
		return suma;
	}

	public static List esPrimo(List<Integer> lis) {
		Integer n = 0;
		List<Integer> lis2 = new ArrayList<>();
		for (int i = 0; i < lis.size(); i++) {
			n = lis.get(i);
			Boolean u = true;
			for (int j = 2; j < n; j++) {
				if (n % j == 0) {
					u = false;
				}
				if (u) {
					lis2.add(n);
					break;
				}
			}
		}
		return lis2;
	}

	public static List esPerfecto(List<Integer> lis) {
		Integer n = 0;
		Integer suma = 0;
		List<Integer> lis3 = new ArrayList<>();
		for (int i = 1; i <lis.size(); i++) {
			n = lis.get(i);
			if (n % i == 0) {
				suma += i;
			}
			if (n == suma) {
				lis3.add(n);
			}
		}
		return lis3;
	}
}
