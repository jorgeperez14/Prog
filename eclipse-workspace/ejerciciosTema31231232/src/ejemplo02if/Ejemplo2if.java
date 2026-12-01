package ejemplo02if;

public class Ejemplo2if {
	public static void main(String[] args) {
		Integer a = 44,b=8,c=55,mayor=0;
	
		if (a > b) {
			if (a > c) {
				mayor = a;
			} else {
				mayor = c;
			}
		} else {
			if (c > b) {
				mayor = c;
			} else {
				mayor = b;
			}
		}

		System.out.println("El mayor es: " + mayor);
	}
}
