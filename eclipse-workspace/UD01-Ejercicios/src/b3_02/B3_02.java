package b3_02;

import java.util.Scanner;

public class B3_02 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Dame un numero entero");
		Integer mod=7-(sc.nextInt()%7);
		System.out.println("Hay que sumarle "+mod+" para que sea múltiplo de siete. Si el número anterior es exactamente 7, el número que me has dado es ya múlti");
		sc.close();
}
}
