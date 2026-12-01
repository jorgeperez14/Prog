package ejercicios;

import java.util.ArrayList;
import java.util.List;

import utiles.Utiles;

public class Ejercicios {
	public class Contador {
		public static Integer contadorDePares(List<Integer> lis) {
			Integer cont = Utiles.encuentraPares(lis).size();
			return cont;
		}
	}

	public class Suma {
		public static Integer suma(List<Integer> lis) {
			Integer suma = 0;
			for (Integer par : Utiles.encuentraPares(lis)) {
				suma += par;
			}
			return suma;
		}

		public static Double sumaNotas(List<Integer> lis, Double umbral) {
			Double suma = 0.0;
			for (Integer e : lis) {
				if (e >= umbral) {
					suma += e;
				}
			}

			return suma;
		}
	}

	public class Max_Min {
		public static List<Integer> buscaMax_Min(List<Integer> lis) {
			List<Integer> max_min = new ArrayList<Integer>();
			Integer max = null;
			Integer min = null;
			for (Integer e : lis) {
				if (max == null || e > max) {
					max = e;
				} else if (min == null || e < min) {
					min = e;
				}
			}
			max_min.add(max, min);
			return max_min;
		}

		public static List<Integer> buscaMinMax(List<Integer> lis) {
			List<Integer> max_min = new ArrayList<Integer>();

			return max_min;
		}
	}

	public class Busqueda {
		public static Boolean buscoCosas(List<Integer> lis) {
			Boolean res = false;
			for (Integer e : lis) {
				if (e % 2 != 0) {
					res = true;
					break;
				}
			}
			return res;
		}
	}

	public class Comprobacion {
		public static Boolean comprueboCosas(List<Integer> lis) {
			Boolean res = true;
			for (Integer e : lis) {
				if (Utiles.esPrimo(e)) {
					res = false;
				}
			}
			return res;
		}

		public static Boolean crece(List<Integer> lis) {
			Boolean res = true;
			for (int i = 0; i < lis.size() - 1; i++) {
				Integer n1 = lis.get(i);
				Integer n2 = lis.get(i + 1);
				if (n1 > n2) {
					res = false;
					break;
				}
			}
			return res;
		}

		public static Boolean decrece(List<Integer> lis) {
			Boolean res = true;
			for (int i = 0; i < lis.size() - 1; i++) {
				Integer n1 = lis.get(i);
				Integer n2 = lis.get(i + 1);
				if (n2 > n1) {
					res = false;
					break;
				}
			}
			return res;
		}
	}

	public class MezclaSumaBusqueda {
		public static Boolean esSumaPrimaDePrimos(List<Integer> lis) {
			Boolean res = false;
			Integer suma = 0;
			for (Integer e : lis) {
				if (Utiles.esPrimo(e)) {
					suma += e;
				}
			}
			if (Utiles.esPrimo(suma)) {
				res = true;
			}
			return res;
		}
	}

	public class Seleccion {
		public static List<Integer> seleccionaSupervivientes(List<Integer> lis) {
			List<Integer> res = new ArrayList<Integer>();
			for (Integer e : lis) {
				if (Utiles.esPrimo(e)) {
					res.add(e);
				}
			}
			return res;
		}

	}
}
