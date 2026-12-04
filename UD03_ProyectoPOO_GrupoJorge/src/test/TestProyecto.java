//package test;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//import tipos.Biblioteca;
//import tipos.JuegoBiblioteca;
//import tipos.Plataforma;
//import tipos.Tienda;
//import tipos.Videojuego;
//
//public class TestProyecto {
//
//	public static void main(String[] args) {
//
//		// ============================================================
//		// CREACIÓN DE OBJETOS
//		// ============================================================
//		System.out.println("===== CREACIÓN DE OBJETOS =====");
//
//		String[] generos = { "Aventura", "Shooter", "Deportes", "RPG" };
//
//		// 20 videojuegos: Juego1..Juego20, precios 10, 15, 20... 105
//		List<Videojuego> juegos = new ArrayList<>();
//		for (int i = 1; i <= 20; i++) {
//			Videojuego v = new Videojuego("Juego" + i, 10.0 + 5 * (i - 1), i, generos[(i - 1) % 4],
//					LocalDate.now().minusYears(i - 1), 5.0 + (i % 5), i % 2 == 0, 10 * i, "Dev" + (i % 3));
//			juegos.add(v);
//		}
//
//		// 20 usuarios: user1..user20 con 500 € y su biblioteca
//		List<Usuario> usuarios = new ArrayList<>();
//		for (int i = 1; i <= 20; i++) {
//			Usuario u = new Usuario(i, "Nombre" + i, "Apellido" + i, "user" + i, "user" + i + "@mail.com",
//					LocalDate.now().minusYears(20), LocalDate.now().minusYears(2), 500.0);
//			u.setBiblioteca(new Biblioteca(i, "Biblioteca" + i, "user" + i, new ArrayList<>(), new ArrayList<>()));
//			usuarios.add(u);
//		}
//
//		Tienda tienda = new Tienda(new ArrayList<>(juegos));
//		Plataforma plataforma = new Plataforma(new ArrayList<>(), new ArrayList<>(juegos), tienda);
//
//		System.out.println("Videojuegos creados: " + juegos.size());
//		System.out.println("Usuarios creados: " + usuarios.size());
//
//		// Constructores con datos inválidos
//		try {
//			new Videojuego(" ", 10.0, 99, "G", LocalDate.now(), 5.0, true, 10, "D");
//		} catch (IllegalArgumentException e) {
//			System.out.println("Videojuego con nombre vacío: " + e.getMessage());
//		}
//		try {
//			new Biblioteca(0, "N", "U", new ArrayList<>(), new ArrayList<>());
//		} catch (IllegalArgumentException e) {
//			System.out.println("Biblioteca con id 0: " + e.getMessage());
//		}
//		try {
//			new Tienda(new ArrayList<>());
//		} catch (IllegalArgumentException e) {
//			System.out.println("Tienda sin catálogo: " + e.getMessage());
//		}
//
//		// ============================================================
//		// VIDEOJUEGO
//		// ============================================================
//		System.out.println("\n===== VIDEOJUEGO =====");
//
//		Videojuego v1 = juegos.get(0);
//		System.out.println("getNombre: " + v1.getNombre());
//		System.out.println("getPrecio: " + v1.getPrecio());
//		System.out.println("getId: " + v1.getId());
//		System.out.println("getGenero: " + v1.getGenero());
//		System.out.println("getFechaLanzamiento: " + v1.getFechaLanzamiento());
//		System.out.println("getPuntuacion: " + v1.getPuntuacion());
//		System.out.println("getMultijugador: " + v1.getMultijugador());
//		System.out.println("getDuracionAprox: " + v1.getDuracionAprox());
//		System.out.println("getDesarrolladora: " + v1.getDesarrolladora());
//		System.out.println("getDescuento: " + v1.getDescuento());
//		System.out.println("getAntiguedad: " + v1.getAntiguedad());
//		System.out.println("esGratis: " + v1.esGratis());
//		System.out.println("precioDescuentoIVA (sin descuento): " + v1.precioDescuentoIVA());
//		System.out.println("esAntiguo: " + v1.esAntiguo());
//
//		System.out.println("--- antigüedad de los 20 juegos ---");
//		for (Videojuego v : juegos) {
//			System.out.println(v.getNombre() + " -> " + v.getAntiguedad() + " años -> " + v.esAntiguo());
//		}
//
//		Videojuego extra = new Videojuego("Extra", 100.0, 21, "Terror", LocalDate.now().minusYears(3), 8.5, true, 15,
//				"DevX");
//		extra.setNombre("Extra 2");
//		extra.setPrecio(200.0);
//		extra.setGenero("Puzzle");
//		extra.setPuntuacion(9.0);
//		extra.setDuracionAprox(30);
//		System.out.println("Tras los setters: " + extra.getNombre() + ", " + extra.getPrecio() + ", "
//				+ extra.getGenero() + ", " + extra.getPuntuacion() + ", " + extra.getDuracionAprox());
//		extra.setDescuento(true);
//		System.out.println("Con descuento: getDescuento=" + extra.getDescuento() + ", precioDescuentoIVA="
//				+ extra.precioDescuentoIVA());
//		extra.setDescuento(false);
//		System.out.println("Sin descuento: precioDescuentoIVA=" + extra.precioDescuentoIVA());
//
//		Videojuego gratis = new Videojuego("Gratis", 0.0, 22, "Aventura", LocalDate.now(), 5.0, false, 1, "DevX");
//		System.out.println("Juego gratis -> esGratis: " + gratis.esGratis());
//
//		System.out.println("mostrarInformacion:\n" + v1.mostrarInformacion());
//		System.out.println("toString: " + v1);
//		Videojuego copiaV1 = new Videojuego("Juego1", 10.0, 1, "Aventura", LocalDate.now(), 6.0, false, 10, "Dev1");
//		System.out.println("equals (mismo juego): " + v1.equals(v1));
//		System.out.println("equals (copia con los mismos datos): " + v1.equals(copiaV1));
//		System.out.println("equals (otro juego): " + v1.equals(juegos.get(1)));
//		System.out.println("equals (null): " + v1.equals(null));
//		System.out.println("hashCode v1: " + v1.hashCode() + " / copia: " + copiaV1.hashCode());
//
//		// ============================================================
//		// PLATAFORMA: USUARIOS
//		// ============================================================
//		System.out.println("\n===== PLATAFORMA: USUARIOS =====");
//
//		System.out.println("contarUsuarios (antes): " + plataforma.contarUsuarios());
//		for (Usuario u : usuarios) {
//			plataforma.registrarUsuario(u);
//		}
//		System.out.println("contarUsuarios (tras registrar 20): " + plataforma.contarUsuarios());
//		plataforma.registrarUsuario(usuarios.get(4));
//		System.out.println("contarUsuarios (tras registrar uno repetido): " + plataforma.contarUsuarios());
//		System.out.println("getUsuarios: " + plataforma.getUsuarios().size() + " usuarios");
//
//		System.out.println("buscarUsuarioPorId(5): " + plataforma.buscarUsuarioPorId(5));
//		System.out.println("buscarUsuarioPorId(99): " + plataforma.buscarUsuarioPorId(99));
//		System.out.println("buscarUsuarioPorApodo(user7): " + plataforma.buscarUsuarioPorApodo("user7"));
//		System.out.println("buscarUsuarioPorApodo(zzz): " + plataforma.buscarUsuarioPorApodo("zzz"));
//		System.out.println(
//				"buscarUsuarioPorEmail(user9@mail.com): " + plataforma.buscarUsuarioPorEmail("user9@mail.com"));
//		System.out.println("buscarUsuarioPorEmail(zzz): " + plataforma.buscarUsuarioPorEmail("zzz"));
//		System.out.println("existeUsuario(1): " + plataforma.existeUsuario(1));
//		System.out.println("existeUsuario(99): " + plataforma.existeUsuario(99));
//
//		System.out.println("--- mostrarUsuarios ---");
//		plataforma.mostrarUsuarios();
//
//		System.out.println("modificarUsuario(20): "
//				+ plataforma.modificarUsuario(20, "Nuevo", "Apellido Nuevo", "nuevo20", "nuevo20@mail.com", 123.0));
//		System.out.println("Usuario 20 tras modificar: " + plataforma.buscarUsuarioPorId(20));
//		System.out.println("modificarUsuario(99): " + plataforma.modificarUsuario(99, "N", "A", "a", "e", 1.0));
//		plataforma.modificarUsuario(20, "Nombre20", "Apellido20", "user20", "user20@mail.com", 500.0);
//
//		plataforma.eliminarUsuario(20);
//		System.out.println("Tras eliminarUsuario(20): existeUsuario(20)=" + plataforma.existeUsuario(20)
//				+ ", contarUsuarios=" + plataforma.contarUsuarios());
//		plataforma.registrarUsuario(usuarios.get(19));
//		System.out.println("Tras volver a registrarlo: contarUsuarios=" + plataforma.contarUsuarios());
//
//		// ============================================================
//		// PLATAFORMA: VIDEOJUEGOS
//		// ============================================================
//		System.out.println("\n===== PLATAFORMA: VIDEOJUEGOS =====");
//
//		System.out.println("contarVideojuegos: " + plataforma.contarVideojuegos());
//		System.out.println("getVideojuegos: " + plataforma.getVideojuegos().size() + " juegos");
//		System.out.println("getTienda: " + (plataforma.getTienda() == tienda));
//		System.out.println("buscarVideojuegoPorId(3): " + plataforma.buscarVideojuegoPorId(3).getNombre());
//		System.out.println("buscarVideojuegoPorId(99): " + plataforma.buscarVideojuegoPorId(99));
//		System.out.println(
//				"buscarVideojuegoPorNombre(Juego4): " + plataforma.buscarVideojuegoPorNombre("Juego4").getId());
//		System.out.println("buscarVideojuegoPorNombre(Nada): " + plataforma.buscarVideojuegoPorNombre("Nada"));
//		System.out.println("existeVideojuego(5): " + plataforma.existeVideojuego(5));
//		System.out.println("existeVideojuego(99): " + plataforma.existeVideojuego(99));
//
//		System.out.println("--- mostrarVideojuegos ---");
//		plataforma.mostrarVideojuegos();
//		System.out.println("--- mostrarCatalogo ---");
//		plataforma.mostrarCatalogo();
//
//		System.out.println("modificarVideojuego(20): "
//				+ plataforma.modificarVideojuego(20, "Otro", 70.0, "Terror", 9.0, 50, false));
//		System.out.println("Juego 20 tras modificar: " + plataforma.buscarVideojuegoPorId(20).getNombre() + ", "
//				+ plataforma.buscarVideojuegoPorId(20).getPrecio() + ", "
//				+ plataforma.buscarVideojuegoPorId(20).getGenero());
//		System.out.println("modificarVideojuego con nombre vacío: "
//				+ plataforma.modificarVideojuego(20, " ", 70.0, "Terror", 9.0, 50, false));
//		System.out.println("modificarVideojuego con precio negativo: "
//				+ plataforma.modificarVideojuego(20, "X", -1.0, "Terror", 9.0, 50, false));
//		System.out.println(
//				"modificarVideojuego(99): " + plataforma.modificarVideojuego(99, "X", 1.0, "G", 1.0, 1, false));
//		plataforma.modificarVideojuego(20, "Juego20", 105.0, "RPG", 5.0, 200, false);
//
//		plataforma.anadirVideojuego(extra);
//		System.out.println("Tras anadirVideojuego(extra): plataforma=" + plataforma.contarVideojuegos() + ", tienda="
//				+ tienda.getCatalogo().size());
//		System.out.println("eliminarVideojuego(21): " + plataforma.eliminarVideojuego(21));
//		System.out.println("Tras eliminarVideojuego(21): plataforma=" + plataforma.contarVideojuegos() + ", tienda="
//				+ tienda.getCatalogo().size());
//		System.out.println("eliminarVideojuego(21) otra vez: " + plataforma.eliminarVideojuego(21));
//
//		System.out.println("filtrarPorGenero(Shooter): " + plataforma.filtrarPorGenero("Shooter").size() + " juegos");
//		System.out.println("filtrarPorGenero(Terror): " + plataforma.filtrarPorGenero("Terror").size() + " juegos");
//
//		// ============================================================
//		// OFERTAS
//		// ============================================================
//		System.out.println("\n===== OFERTAS =====");
//
//		System.out.println("anadirOferta(1): " + plataforma.anadirOferta(1));
//		System.out.println("anadirOferta(2): " + plataforma.anadirOferta(2));
//		System.out.println("anadirOferta(3): " + plataforma.anadirOferta(3));
//		System.out.println("anadirOferta(3) repetida: " + plataforma.anadirOferta(3));
//		System.out.println("anadirOferta(99): " + plataforma.anadirOferta(99));
//		System.out.println("--- mostrarOfertas ---");
//		plataforma.mostrarOfertas();
//		System.out.println("precioDescuentoIVA del juego 1 (oferta): " + juegos.get(0).precioDescuentoIVA());
//		System.out.println("eliminarOferta(3): " + plataforma.eliminarOferta(3));
//		System.out.println("eliminarOferta(3) repetida: " + plataforma.eliminarOferta(3));
//		System.out.println("eliminarOferta(99): " + plataforma.eliminarOferta(99));
//		System.out.println("Juegos en oferta ahora: " + tienda.videojuegosOferta().size());
//
//		// ============================================================
//		// COMPRAS Y SALDO
//		// ============================================================
//		System.out.println("\n===== COMPRAS Y SALDO =====");
//
//		System.out.println("consultarSaldo(1): " + plataforma.consultarSaldo(1));
//		System.out.println("consultarSaldo(99): " + plataforma.consultarSaldo(99));
//		System.out.println("anadirSaldo(1, 50): " + plataforma.anadirSaldo(1, 50.0));
//		System.out.println("consultarSaldo(1) tras añadir: " + plataforma.consultarSaldo(1));
//		System.out.println("anadirSaldo(1, -5): " + plataforma.anadirSaldo(1, -5.0));
//		System.out.println("anadirSaldo(99, 10): " + plataforma.anadirSaldo(99, 10.0));
//
//		// Cada usuario u compra los juegos 1..k, con k = (u % 3) + 1
//		for (int u = 1; u <= 20; u++) {
//			int k = (u % 3) + 1;
//			for (int g = 1; g <= k; g++) {
//				boolean comprado = plataforma.comprarVideojuego(u, g);
//				System.out.println("Usuario " + u + " compra Juego" + g + ": " + comprado);
//			}
//		}
//		System.out.println("comprarVideojuego repetido (1, 1): " + plataforma.comprarVideojuego(1, 1));
//		System.out.println("comprarVideojuego usuario inexistente: " + plataforma.comprarVideojuego(99, 1));
//		System.out.println("comprarVideojuego juego inexistente: " + plataforma.comprarVideojuego(1, 99));
//
//		// Saldo insuficiente
//		usuarios.get(19).setSaldo(1.0);
//		System.out.println("Usuario 20 con 1 € compra Juego20 (105 €): " + plataforma.comprarVideojuego(20, 20));
//		usuarios.get(19).setSaldo(500.0);
//
//		System.out.println("comprobarPropiedadJuego(1, 1): " + plataforma.comprobarPropiedadJuego(1, 1));
//		System.out.println("comprobarPropiedadJuego(1, 20): " + plataforma.comprobarPropiedadJuego(1, 20));
//		System.out.println("comprobarPropiedadJuego(99, 1): " + plataforma.comprobarPropiedadJuego(99, 1));
//		System.out.println("Saldo usuario 1 tras comprar: " + plataforma.consultarSaldo(1));
//		System.out.println("calcularGastoTotal(1): " + plataforma.calcularGastoTotal(1));
//		System.out.println("calcularGastoTotal(99): " + plataforma.calcularGastoTotal(99));
//		System.out.println("calcularValorBiblioteca(1): " + plataforma.calcularValorBiblioteca(1));
//		System.out.println("calcularValorBiblioteca(99): " + plataforma.calcularValorBiblioteca(99));
//
//		// ============================================================
//		// USUARIO
//		// ============================================================
//		System.out.println("\n===== USUARIO =====");
//
//		Usuario u1 = usuarios.get(0);
//		System.out.println("getId: " + u1.getId());
//		System.out.println("getNombre: " + u1.getNombre());
//		System.out.println("getApellidos: " + u1.getApellidos());
//		System.out.println("getApodo: " + u1.getApodo());
//		System.out.println("getEmail: " + u1.getEmail());
//		System.out.println("getFechaNacimiento: " + u1.getFechaNacimiento());
//		System.out.println("getFechaRegistro: " + u1.getFechaRegistro());
//		System.out.println("getSaldo: " + u1.getSaldo());
//		System.out.println("getBiblioteca: " + u1.getBiblioteca().getNombre());
//		System.out.println("getEdad: " + u1.getEdad());
//		System.out.println("getAntiguedadCuenta: " + u1.getAntiguedadCuenta());
//
//		Usuario aux = new Usuario(50, "Aux", "Auxiliar", "aux", "aux@mail.com", LocalDate.now().minusYears(30),
//				LocalDate.now().minusYears(4), 100.0);
//		aux.setNombre("Nuevo");
//		aux.setApellidos("Apellido Nuevo");
//		aux.setApodo("auxNuevo");
//		aux.setEmail("nuevo@mail.com");
//		aux.setSaldo(80.0);
//		System.out.println("Tras los setters: " + aux);
//		aux.ModificarDatos("Otro", "Otros", "otro", "otro@mail.com", 60.0);
//		System.out.println("Tras ModificarDatos: " + aux);
//		aux.anadirSaldo(15.5);
//		System.out.println("anadirSaldo(15.5): " + aux.getSaldo());
//		System.out.println("retirarSaldo(null): " + aux.retirarSaldo(null));
//		System.out.println("retirarSaldo(0): " + aux.retirarSaldo(0.0));
//		System.out.println("retirarSaldo(-5): " + aux.retirarSaldo(-5.0));
//		System.out.println("retirarSaldo(1000): " + aux.retirarSaldo(1000.0));
//		System.out.println("retirarSaldo(25.5): " + aux.retirarSaldo(25.5));
//		System.out.println("Saldo final: " + aux.getSaldo());
//
//		System.out.println("--- usuario SIN biblioteca ---");
//		System.out.println("comprarVideojuego: " + aux.comprarVideojuego(juegos.get(5)));
//		System.out.println("comprobarPropiedadJuego: " + aux.comprobarPropiedadJuego(1));
//		System.out.println("calcularGastoTotal: " + aux.calcularGastoTotal());
//		System.out.println("calcularValorBiblioteca: " + aux.calcularValorBiblioteca());
//		System.out.println("mostrarJuegosFavoritos: " + aux.mostrarJuegosFavoritos());
//		System.out.println("mostrarEstadisticas: " + aux.mostrarEstadisticas());
//
//		System.out.println("--- usuario CON biblioteca (compra directa) ---");
//		aux.setBiblioteca(new Biblioteca(50, "Biblioteca aux", "otro", new ArrayList<>(), new ArrayList<>()));
//		aux.setSaldo(300.0);
//		System.out.println("comprarVideojuego(null): " + aux.comprarVideojuego(null));
//		System.out.println("comprarVideojuego(Juego10, 55 €): " + aux.comprarVideojuego(juegos.get(9)));
//		System.out.println("comprarVideojuego repetido: " + aux.comprarVideojuego(juegos.get(9)));
//		System.out.println("Saldo tras comprar: " + aux.getSaldo());
//		System.out.println("Compra de juego caro (500 €): "
//				+ aux.comprarVideojuego(new Videojuego("Caro", 500.0, 60, "G", LocalDate.now(), 5.0, true, 1, "D")));
//		System.out.println("comprobarPropiedadJuego(10): " + aux.comprobarPropiedadJuego(10));
//		System.out.println("comprobarPropiedadJuego(11): " + aux.comprobarPropiedadJuego(11));
//		System.out.println("calcularGastoTotal: " + aux.calcularGastoTotal());
//		System.out.println("calcularValorBiblioteca: " + aux.calcularValorBiblioteca());
//		aux.getBiblioteca().getVideojuegos().get(0).setFavorito(true);
//		System.out.println("--- mostrarJuegosFavoritos ---");
//		System.out.println(aux.mostrarJuegosFavoritos());
//		System.out.println("mostrarEstadisticas:\n" + aux.mostrarEstadisticas());
//		System.out.println("mostrarInformacion:\n" + aux.mostrarInformacion());
//
//		Usuario copiaU1 = new Usuario(1, "Nombre1", "Apellido1", "user1", "user1@mail.com",
//				LocalDate.now().minusYears(20), LocalDate.now().minusYears(2), u1.getSaldo());
//		System.out.println("equals (mismo usuario): " + u1.equals(u1));
//		System.out.println("equals (copia con los mismos datos): " + u1.equals(copiaU1));
//		System.out.println("equals (otro usuario): " + u1.equals(usuarios.get(1)));
//		System.out.println("equals (null): " + u1.equals(null));
//		System.out.println("hashCode u1: " + u1.hashCode() + " / copia: " + copiaU1.hashCode());
//		System.out.println("toString: " + u1);
//
//		// ============================================================
//		// BIBLIOTECA Y JUEGOBIBLIOTECA
//		// ============================================================
//		System.out.println("\n===== BIBLIOTECA Y JUEGOBIBLIOTECA =====");
//
//		System.out.println("buscarBibliotecaUsuario(1): " + plataforma.buscarBibliotecaUsuario(1).getNombre());
//		System.out.println("buscarBibliotecaUsuario(99): " + plataforma.buscarBibliotecaUsuario(99));
//		System.out.println("obtenerJuegosAdquiridos(1): " + plataforma.obtenerJuegosAdquiridos(1).size() + " juegos");
//		System.out.println("obtenerJuegosAdquiridos(99): " + plataforma.obtenerJuegosAdquiridos(99));
//		System.out.println(
//				"buscarJuegoBiblioteca(1, 1): " + plataforma.buscarJuegoBiblioteca(1, 1).getVideojuego().getNombre());
//		System.out.println("buscarJuegoBiblioteca(1, 20): " + plataforma.buscarJuegoBiblioteca(1, 20));
//
//		JuegoBiblioteca jb = plataforma.buscarJuegoBiblioteca(1, 1);
//		jb.anadeHora(2.5);
//		jb.anadeHora(1.5);
//		jb.marcaFav(true);
//		jb.cambiarEstadoInstalacion();
//		plataforma.buscarJuegoBiblioteca(1, 2).anadeHora(10.0);
//
//		System.out.println("calcularHorasJugadas(1): " + plataforma.calcularHorasJugadas(1));
//		System.out.println("calcularHorasJugadas(99): " + plataforma.calcularHorasJugadas(99));
//		System.out.println("--- mostrarBiblioteca(1) ---");
//		plataforma.mostrarBiblioteca(1);
//		System.out.println("--- mostrarJuegosFavoritos(1) ---");
//		plataforma.mostrarJuegosFavoritos(1);
//		System.out.println("mostrarEstadisticasUsuario(1):\n" + plataforma.mostrarEstadisticasUsuario(1));
//		System.out.println("mostrarEstadisticasUsuario(99): " + plataforma.mostrarEstadisticasUsuario(99));
//
//		System.out.println("--- JuegoBiblioteca ---");
//		System.out.println("getVideojuego: " + jb.getVideojuego().getNombre());
//		System.out.println("getFechaAdquisicion: " + jb.getFechaAdquisicion());
//		System.out.println("getHorasJugadas: " + jb.getHorasJugadas());
//		System.out.println("getFavorito: " + jb.getFavorito());
//		System.out.println("getInstalado: " + jb.getInstalado());
//		System.out.println("getPrecioCompra: " + jb.getPrecioCompra());
//		System.out.println("mostrarInformacion:\n" + jb.mostrarInformacion());
//
//		JuegoBiblioteca jbAux = new JuegoBiblioteca(juegos.get(0), LocalDate.now(), 2.0, false, false, 9.0);
//		jbAux.setVideojuego(juegos.get(1));
//		jbAux.setHorasJugadas(12.0);
//		jbAux.setFavorito(true);
//		jbAux.setInstalado(true);
//		jbAux.setPrecioCompra(5.0);
//		System.out.println("Tras los setters: " + jbAux.getVideojuego().getNombre() + ", " + jbAux.getHorasJugadas()
//				+ " h, favorito=" + jbAux.getFavorito() + ", instalado=" + jbAux.getInstalado() + ", precioCompra="
//				+ jbAux.getPrecioCompra());
//		jbAux.marcaFav(false);
//		jbAux.cambiarEstadoInstalacion();
//		System.out.println("Tras marcaFav(false) y cambiarEstadoInstalacion: favorito=" + jbAux.getFavorito()
//				+ ", instalado=" + jbAux.getInstalado());
//
//		System.out.println("--- Biblioteca directa (usuario 3) ---");
//		Biblioteca b = usuarios.get(2).getBiblioteca();
//		System.out.println("getId: " + b.getId());
//		System.out.println("getNombre: " + b.getNombre());
//		System.out.println("getUsuario: " + b.getUsuario());
//		System.out.println("getVideojuegos: " + b.getVideojuegos().size() + " juegos");
//		System.out.println("getAmigos: " + b.getAmigos().size() + " amigos");
//		System.out.println("searchVideojuego(1): " + b.searchVideojuego(1));
//		System.out.println("searchVideojuego(20): '" + b.searchVideojuego(20) + "'");
//		System.out.println("searchVideojuego(\"Juego2\"): " + b.searchVideojuego("Juego2"));
//		System.out.println("searchVideojuego(\"Nada\"): " + b.searchVideojuego("Nada"));
//		System.out.println("--- mostrarJuegos ---");
//		b.mostrarJuegos();
//		System.out.println("--- mostrarJuegosFav ---");
//		b.mostrarJuegosFav();
//		System.out.println("valorTotalBiblioteca: " + b.valorTotalBiblioteca());
//		System.out.println("valorTotalHorasJugadas: " + b.valorTotalHorasJugadas());
//		System.out.println("gastoTotalBiblioteca: " + b.gastoTotalBiblioteca());
//		JuegoBiblioteca nuevo = new JuegoBiblioteca(juegos.get(15), LocalDate.now(), 0.0, false, false, 80.0);
//		b.addVideojuego(nuevo);
//		System.out.println("Tras addVideojuego: " + b.getVideojuegos().size() + " juegos");
//		b.delVideojuego(nuevo);
//		System.out.println("Tras delVideojuego: " + b.getVideojuegos().size() + " juegos");
//		b.setUsuario("otroNombre");
//		System.out.println("Tras setUsuario: " + b.getUsuario());
//		b.setUsuario("user3");
//		List<JuegoBiblioteca> listaJuegos = new ArrayList<>();
//		listaJuegos.add(nuevo);
//		List<Usuario> listaAmigos = new ArrayList<>();
//		listaAmigos.add(usuarios.get(5));
//		Biblioteca bAux = new Biblioteca(100, "Biblioteca de prueba", "prueba", new ArrayList<>(), new ArrayList<>());
//		bAux.setVideojuegos(listaJuegos);
//		bAux.setAmigos(listaAmigos);
//		System.out.println("bAux tras setVideojuegos/setAmigos: " + bAux.getVideojuegos().size() + " juego, "
//				+ bAux.getAmigos().size() + " amigo");
//		bAux.addAmigo(usuarios.get(6));
//		System.out.println("bAux tras addAmigo: " + bAux.getAmigos().size() + " amigos");
//		System.out.println("--- bAux.mostrarAmigos ---");
//		bAux.mostrarAmigos();
//		bAux.delAmigo(usuarios.get(6));
//		System.out.println("bAux tras delAmigo: " + bAux.getAmigos().size() + " amigo");
//
//		// ============================================================
//		// AMIGOS
//		// ============================================================
//		System.out.println("\n===== AMIGOS =====");
//
//		System.out.println("anadirAmigo(1, 2): " + plataforma.anadirAmigo(1, 2));
//		System.out.println("anadirAmigo(1, 3): " + plataforma.anadirAmigo(1, 3));
//		System.out.println("anadirAmigo(1, 2) repetido: " + plataforma.anadirAmigo(1, 2));
//		System.out.println("anadirAmigo(1, 1) a sí mismo: " + plataforma.anadirAmigo(1, 1));
//		System.out.println("anadirAmigo(1, 99): " + plataforma.anadirAmigo(1, 99));
//		System.out.println("anadirAmigo(99, 1): " + plataforma.anadirAmigo(99, 1));
//		System.out.println("buscarAmigo(1, 2): " + plataforma.buscarAmigo(1, 2));
//		System.out.println("buscarAmigo(1, 4): " + plataforma.buscarAmigo(1, 4));
//		System.out.println("buscarAmigo(99, 1): " + plataforma.buscarAmigo(99, 1));
//		System.out.println("--- mostrarAmigos(1) ---");
//		plataforma.mostrarAmigos(1);
//		System.out.println("eliminarAmigo(1, 2): " + plataforma.eliminarAmigo(1, 2));
//		System.out.println("eliminarAmigo(1, 2) repetido: " + plataforma.eliminarAmigo(1, 2));
//		System.out.println("eliminarAmigo(99, 1): " + plataforma.eliminarAmigo(99, 1));
//		System.out.println("--- mostrarAmigos(1) tras eliminar ---");
//		plataforma.mostrarAmigos(1);
//
//		// ============================================================
//		// ESTADÍSTICAS DE LA PLATAFORMA
//		// ============================================================
//		System.out.println("\n===== ESTADÍSTICAS DE LA PLATAFORMA =====");
//
//		System.out.println("contarUsuarios: " + plataforma.contarUsuarios());
//		System.out.println("contarVideojuegos: " + plataforma.contarVideojuegos());
//		System.out.println("calcularIngresosTotales: " + plataforma.calcularIngresosTotales());
//		System.out.println("videojuegoMasPopular: " + plataforma.videojuegoMasPopular().getNombre());
//		System.out.println("videojuegoMasJugado: " + plataforma.videojuegoMasJugado().getNombre());
//		System.out.println("mostrarEstadisticasPlataforma:\n" + plataforma.mostrarEstadisticasPlataforma());
//
//		System.out.println("--- primeraVentanaDePrecioObjetivo (precios 10, 15, 20... 105) ---");
//		System.out.println("(3, 100.0): " + plataforma.primeraVentanaDePrecioObjetivo(3, 100.0));
//		System.out.println("(3, 300.0): " + plataforma.primeraVentanaDePrecioObjetivo(3, 300.0));
//		System.out.println("(1, 105.0): " + plataforma.primeraVentanaDePrecioObjetivo(1, 105.0));
//		System.out.println("(20, 1150.0): " + plataforma.primeraVentanaDePrecioObjetivo(20, 1150.0));
//		System.out.println("(3, 10000.0): " + plataforma.primeraVentanaDePrecioObjetivo(3, 10000.0));
//		System.out.println("(0, 10.0): " + plataforma.primeraVentanaDePrecioObjetivo(0, 10.0));
//		System.out.println("(21, 10.0): " + plataforma.primeraVentanaDePrecioObjetivo(21, 10.0));
//		System.out.println("(null, 10.0): " + plataforma.primeraVentanaDePrecioObjetivo(null, 10.0));
//		System.out.println("(3, null): " + plataforma.primeraVentanaDePrecioObjetivo(3, null));
//
//		// ============================================================
//		// TIENDA
//		// ============================================================
//		System.out.println("\n===== TIENDA =====");
//
//		System.out.println("getCatalogo: " + tienda.getCatalogo().size() + " juegos");
//		System.out.println("buscaVideojuego(Juego7): " + tienda.buscaVideojuego("Juego7").getId());
//		System.out.println("buscaVideojuego(Nada): " + tienda.buscaVideojuego("Nada"));
//		System.out.println("filtraGenero(RPG): " + tienda.filtraGenero("RPG").size() + " juegos");
//		System.out.println("videojuegosOferta: " + tienda.videojuegosOferta().size() + " juegos");
//		tienda.añadirVideojuego(extra);
//		System.out.println("Tras añadirVideojuego: " + tienda.getCatalogo().size() + " juegos");
//		tienda.eliminarVideojuego(extra);
//		System.out.println("Tras eliminarVideojuego: " + tienda.getCatalogo().size() + " juegos");
//		System.out.println("--- mostrarCatalogo ---");
//		tienda.mostrarCatalogo();
//
//		Videojuego caro = new Videojuego("Caro", 300.0, 70, "G", LocalDate.now(), 5.0, true, 1, "D");
//		Videojuego medio = new Videojuego("Medio", 20.0, 71, "G", LocalDate.now(), 5.0, true, 1, "D");
//		Videojuego barato = new Videojuego("Barato", 5.0, 72, "G", LocalDate.now(), 5.0, true, 1, "D");
//		List<Videojuego> desordenados = new ArrayList<>();
//		desordenados.add(caro);
//		desordenados.add(medio);
//		desordenados.add(barato);
//		Tienda tiendaAux = new Tienda(desordenados);
//		System.out.println("--- ordenarPorPrecio (Caro 300, Medio 20, Barato 5) ---");
//		for (Videojuego v : tiendaAux.ordenarPorPrecio()) {
//			System.out.println(v.getNombre() + " " + v.getPrecio());
//		}
//		System.out.println("Orden original del catálogo: " + tiendaAux.getCatalogo().get(0).getNombre());
//		System.out.println("toString: " + tiendaAux);
//	}
//}