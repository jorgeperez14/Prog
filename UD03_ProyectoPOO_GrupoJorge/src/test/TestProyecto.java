
package test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import tipos.Biblioteca;
import tipos.JuegoBiblioteca;
import tipos.Tienda;
import tipos.Usuario;
import tipos.Videojuego;

public class TestProyecto {

	public static void main(String[] args) {

		System.out.println("========== INICIO DE LAS PRUEBAS ==========");

		// ==========================================
		// 1. CREAR 20 VIDEOJUEGOS
		// ==========================================

		List<Videojuego> videojuegos = new ArrayList<>();

		String[] nombres = { "Minecraft", "GTA V", "The Witcher 3", "Cyberpunk 2077", "Elden Ring",
				"Red Dead Redemption 2", "FIFA 25", "Call of Duty", "Terraria", "Stardew Valley", "Hollow Knight",
				"Dark Souls 3", "Portal 2", "God of War", "The Last of Us", "Forza Horizon 5", "Among Us", "Overwatch",
				"Skyrim", "Subnautica" };

		String[] generos = { "Sandbox", "Accion", "RPG", "RPG", "RPG", "Accion", "Deportes", "Shooter", "Sandbox",
				"Simulacion", "Metroidvania", "RPG", "Puzzle", "Accion", "Aventura", "Carreras", "Social", "Shooter",
				"RPG", "Supervivencia" };

		for (int i = 0; i < 20; i++) {

			Videojuego juego = new Videojuego(nombres[i], 19.99 + i, i + 1, generos[i],
					LocalDate.now().minusYears(i + 1), 5.0 + (i % 5), i % 2 == 0, 20 + i * 5,
					"Desarrolladora " + (i + 1));

			videojuegos.add(juego);
		}

		// Probar métodos de Videojuego

		for (Videojuego juego : videojuegos) {

			juego.getNombre();
			juego.getPrecio();
			juego.getId();
			juego.getGenero();
			juego.getFechaLanzamiento();
			juego.getPuntuacion();
			juego.getMultijugador();
			juego.getDuracionAprox();
			juego.getDesarrolladora();
			juego.getDescuento();

			juego.setNombre(juego.getNombre());
			juego.setPrecio(juego.getPrecio());
			juego.setGenero(juego.getGenero());
			juego.setPuntuacion(juego.getPuntuacion());
			juego.setDuracionAprox(juego.getDuracionAprox());

			juego.setDescuento(true);
			juego.precioDescuentoIVA();
			juego.setDescuento(false);

			juego.esGratis();
			juego.getAntiguedad();
			juego.esAntiguo();
			juego.mostrarInformacion();
			juego.toString();
			juego.hashCode();
			juego.equals(juego);
		}

		System.out.println("20 videojuegos creados y probados.");

		// ==========================================
		// 2. CREAR 20 USUARIOS
		// ==========================================

		List<Usuario> usuarios = new ArrayList<>();

		for (int i = 0; i < 20; i++) {

			Usuario usuario = new Usuario(i + 1, "Nombre" + (i + 1), "Apellido" + (i + 1), "Jugador" + (i + 1),
					"usuario" + (i + 1) + "@gmail.com", LocalDate.of(2000, 1, 1).minusYears(i),
					LocalDate.now().minusYears(i + 1), 500.0);

			usuarios.add(usuario);
		}

		// ==========================================
		// 3. CREAR LAS BIBLIOTECAS
		// ==========================================

		List<Biblioteca> bibliotecas = new ArrayList<>();

		for (int i = 0; i < 20; i++) {

			List<JuegoBiblioteca> juegosUsuario = new ArrayList<>();
			List<Usuario> amigosUsuario = new ArrayList<>();

			// Cada usuario comienza con un videojuego
			JuegoBiblioteca juego = new JuegoBiblioteca(videojuegos.get(i), LocalDate.now(), 10.0, false, true,
					videojuegos.get(i).getPrecio());

			juegosUsuario.add(juego);

			// Añadir un amigo diferente a cada usuario
			amigosUsuario.add(usuarios.get((i + 1) % 20));

			Biblioteca biblioteca = new Biblioteca(i + 1, "Biblioteca de " + usuarios.get(i).getApodo(),
					usuarios.get(i).getApodo(), juegosUsuario, amigosUsuario);

			usuarios.get(i).setBiblioteca(biblioteca);
			bibliotecas.add(biblioteca);
		}

		System.out.println("20 usuarios y 20 bibliotecas creados.");

		// ==========================================
		// 4. PROBAR JUEGOBIBLIOTECA
		// ==========================================

		for (Biblioteca biblioteca : bibliotecas) {

			for (JuegoBiblioteca juego : biblioteca.getVideojuegos()) {

				juego.getVideojuego();
				juego.getFechaAdquisicion();
				juego.getHorasJugadas();
				juego.getFavorito();
				juego.getInstalado();
				juego.getPrecioCompra();

				juego.setVideojuego(juego.getVideojuego());
				juego.setHorasJugadas(15.0);
				juego.setFavorito(true);
				juego.setInstalado(false);
				juego.setPrecioCompra(20.0);

				juego.anadeHora(2.0);
				juego.marcaFav(false);
				juego.cambiarEstadoInstalacion();

				juego.mostrarInformacion();
			}
		}

		System.out.println("Métodos de JuegoBiblioteca probados.");

		// ==========================================
		// 5. PROBAR BIBLIOTECA
		// ==========================================

		for (int i = 0; i < bibliotecas.size(); i++) {

			Biblioteca biblioteca = bibliotecas.get(i);

			biblioteca.getId();
			biblioteca.getNombre();
			biblioteca.getUsuario();
			biblioteca.getVideojuegos();
			biblioteca.getAmigos();

			biblioteca.setUsuario("Usuario modificado");
			biblioteca.setUsuario(usuarios.get(i).getApodo());

			biblioteca.setVideojuegos(new ArrayList<>(biblioteca.getVideojuegos()));

			biblioteca.setAmigos(new ArrayList<>(biblioteca.getAmigos()));

			biblioteca.addVideojuego(new JuegoBiblioteca(videojuegos.get((i + 1) % 20), LocalDate.now(), 0.0, false,
					false, videojuegos.get((i + 1) % 20).getPrecio()));

			biblioteca.searchVideojuego(i + 1);
			biblioteca.searchVideojuego(videojuegos.get(i).getNombre());

			biblioteca.mostrarJuegos();
			biblioteca.mostrarJuegosFav();

			biblioteca.valorTotalBiblioteca();
			biblioteca.valorTotalHorasJugadas();
			biblioteca.gastoTotalBiblioteca();

			biblioteca.addAmigo(usuarios.get((i + 2) % 20));
			biblioteca.mostrarAmigos();

			biblioteca.delAmigo(usuarios.get((i + 2) % 20));

			JuegoBiblioteca ultimoJuego = biblioteca.getVideojuegos().get(biblioteca.getVideojuegos().size() - 1);

			biblioteca.delVideojuego(ultimoJuego);
		}

		System.out.println("Métodos de Biblioteca probados.");

		// ==========================================
		// 6. PROBAR USUARIO
		// ==========================================

		for (Usuario usuario : usuarios) {

			usuario.getId();
			usuario.getNombre();
			usuario.getApellidos();
			usuario.getApodo();
			usuario.getEmail();
			usuario.getFechaNacimiento();
			usuario.getFechaRegistro();
			usuario.getSaldo();
			usuario.getBiblioteca();

			usuario.setNombre(usuario.getNombre());
			usuario.setApellidos(usuario.getApellidos());
			usuario.setApodo(usuario.getApodo());
			usuario.setEmail(usuario.getEmail());
			usuario.setSaldo(500.0);

			usuario.ModificarDatos(usuario.getNombre(), usuario.getApellidos(), usuario.getApodo(), usuario.getEmail(),
					500.0);

			usuario.anadirSaldo(50.0);
			usuario.retirarSaldo(10.0);

			usuario.getEdad();
			usuario.getAntiguedadCuenta();

			usuario.comprobarPropiedadJuego(1);

			usuario.calcularGastoTotal();
			usuario.calcularValorBiblioteca();

			usuario.mostrarJuegosFavoritos();
			usuario.mostrarEstadisticas();
			usuario.mostrarInformacion();

			usuario.toString();
			usuario.hashCode();
			usuario.equals(usuario);
		}

		// Probar compras de videojuegos
		Usuario comprador = usuarios.get(0);

		comprador.comprarVideojuego(videojuegos.get(19));

		// Intentar comprarlo otra vez
		comprador.comprarVideojuego(videojuegos.get(19));

		System.out.println("Métodos de Usuario probados.");

		// ==========================================
		// 7. CREAR Y PROBAR LA TIENDA
		// ==========================================

		List<Videojuego> catalogo = new ArrayList<>(videojuegos);

		Tienda tienda = new Tienda(catalogo);

		tienda.mostrarCatalogo();

		tienda.añadirVideojuego(new Videojuego("Nuevo videojuego", 39.99, 21, "Aventura", LocalDate.now(), 8.5, true,
				50, "Nueva desarrolladora"));

		tienda.buscaVideojuego("Minecraft");
		tienda.filtraGenero("RPG");

		// Poner algunos videojuegos en oferta
		videojuegos.get(0).setDescuento(true);
		videojuegos.get(1).setDescuento(true);
		videojuegos.get(2).setDescuento(true);

		tienda.videojuegosOferta();

		tienda.eliminarVideojuego(videojuegos.get(0));

		System.out.println("Métodos de Tienda probados.");

		// ==========================================
		// FIN
		// ==========================================

		System.out.println("\n========== TODAS LAS PRUEBAS FINALIZADAS ==========");
	}
}
