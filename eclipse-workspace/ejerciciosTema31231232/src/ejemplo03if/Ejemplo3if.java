package ejemplo03if;

public class Ejemplo3if {
	public static void main(String[] args) {
		Integer a = 2000, mes = 2, dias = null;
		if ((a % 4 == 0 & a % 100 != 0) || (a % 400 == 0)) {
			if (mes == 2) {
				dias = 29;
			} else if (mes % 2 != 0 | mes == 8 | mes == 10 | mes == 12) {
				dias = 31;
			} else {
				dias = 30;
			}
		} else {
			{
				if (mes == 2) {
					dias = 28;
				} else if (mes % 2 != 0 | mes == 8 | mes == 10 | mes == 12) {
					dias = 31;
				} else {
					dias = 30;
				}
			}
		}
		System.out.println("El mes " + mes + " del año " + a + " tiene " + dias + " dias.");
	}
}
