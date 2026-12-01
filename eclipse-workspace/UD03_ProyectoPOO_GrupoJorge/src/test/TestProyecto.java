package test;

import java.time.LocalDate;
import tipos.Videojuego;

public class TestProyecto {

	public static void main(String[] args) {

		// 1. CREACIÓN DE VIDEOJUEGOS
		Videojuego v1 = new Videojuego("Minecraft", 29.99, 1, "Sandbox", LocalDate.of(2011, 11, 18), 9.5, true, 100,
				"Mojang");

		Videojuego v2 = new Videojuego("Portal 2", 9.99, 2, "Puzzle", LocalDate.of(2011, 4, 19), 9.8, false, 8,
				"Valve");

		Videojuego v3 = new Videojuego("Juego gratuito", 0.0, 3, "Aventura", LocalDate.of(2025, 1, 1), 7.5, true, 15,
				"Pruebas");

		// 2. GETTERS
		System.out.println("=== GETTERS ===");
		System.out.println(v1.getNombre());
		System.out.println(v1.getPrecio());
		System.out.println(v1.getId());
		System.out.println(v1.getGenero());
		System.out.println(v1.getFechaLanzamiento());
		System.out.println(v1.getPuntuacion());
		System.out.println(v1.getMultijugador());
		System.out.println(v1.getDuracionAprox());
		System.out.println(v1.getDesarrolladora());

		// 3. SETTERS
		System.out.println("\n=== SETTERS ===");
		v1.setNombre("Minecraft Java Edition");
		v1.setPrecio(19.99);
		v1.setGenero("Supervivencia");
		v1.setPuntuacion(10.0);
		v1.setDuracionAprox(120);

		System.out.println(v1.mostrarInformacion());

		// 4. DESCUENTOS
		System.out.println("\n=== DESCUENTOS ===");
		v1.setDescuento(true);
		System.out.println("Con descuento: " + v1.precioDescuentoIVA());

		v1.setDescuento(false);
		System.out.println("Sin descuento: " + v1.precioDescuentoIVA());

		// 5. COMPROBAR SI ES GRATIS
		System.out.println("\n=== JUEGOS GRATUITOS ===");
		System.out.println(v1.esGratis());
		System.out.println(v3.esGratis());

		// 6. ANTIGÜEDAD
		System.out.println("\n=== ANTIGÜEDAD ===");
		System.out.println(v1.getAntiguedad() + " años");
		System.out.println(v2.getAntiguedad() + " años");
		System.out.println(v3.getAntiguedad() + " años");

		// 7. CLASIFICACIÓN POR ANTIGÜEDAD
		System.out.println("\n=== ES ANTIGUO ===");
		System.out.println(v1.esAntiguo());
		System.out.println(v2.esAntiguo());
		System.out.println(v3.esAntiguo());

		// 8. INFORMACIÓN COMPLETA
		System.out.println("\n=== INFORMACIÓN COMPLETA ===");
		System.out.println(v1.mostrarInformacion());
		System.out.println(v2.mostrarInformacion());
		System.out.println(v3.mostrarInformacion());

	}
}