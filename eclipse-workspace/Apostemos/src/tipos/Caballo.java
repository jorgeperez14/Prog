package tipos;

public class Caballo {
	private final String id;
	private Double velocidad;
	private Integer victorias;
	private String nombre;
	private Raza raza;
	public Caballo(String id, Double velocidad, Integer victorias, String nombre, Raza raza) {
		this.id = id;
		this.velocidad = velocidad;
		this.victorias = victorias;
		this.nombre = nombre;
		this.raza = raza;
	}
	public Double getVelocidad() {
		return velocidad;
	}
	public void setVelocidad(Double velocidad) {
		this.velocidad = velocidad;
	}
	public Integer getVictorias() {
		return victorias;
	}
	public void setVictorias(Integer victorias) {
		this.victorias = victorias;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Raza getRaza() {
		return raza;
	}
	public void setRaza(Raza raza) {
		this.raza = raza;
	}
	public String getId() {
		return id;
	}
	
}
