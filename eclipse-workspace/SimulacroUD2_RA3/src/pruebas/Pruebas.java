package pruebas;

import java.util.ArrayList;
import java.util.List;

public class Pruebas {
	public static void main(String[] args) {
		List<Pareja> list = new ArrayList<Pruebas.Pareja>();
		list.add(new Pareja(true, 42));
		list.add(new Pareja(false, 12	));
		System.out.println(list);
	}

	public record Pareja(Boolean valido, Integer valor) {

	}

}
