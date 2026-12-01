package tipos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Usuario {
	private String nombre;
	private String alias;
	private Double saldo;
	private final LocalDate fechaNacimiento;
	private final Integer DNI;
	private Integer apuestasGanadas;
	private Integer apuestasPerdidas;

	public Usuario(String nombre, String alias, Double saldo, LocalDate fechaNacimiento, Integer dNI) {
		super();
		this.nombre = nombre;
		this.alias = alias;
		this.saldo = saldo;
		this.fechaNacimiento = fechaNacimiento;
		DNI = dNI;
		apuestasGanadas = 0;
		apuestasPerdidas = 0;
	}

	public Integer getApuestasGanadas() {
		return apuestasGanadas;
	}

	public void setApuestasGanadas(Integer apuestasGanadas) {
		this.apuestasGanadas = apuestasGanadas;
	}

	public Integer getApuestasPerdidas() {
		return apuestasPerdidas;
	}

	public void setApuestasPerdidas(Integer apuestasPerdidas) {
		this.apuestasPerdidas = apuestasPerdidas;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}

	public String getNombre() {
		return nombre;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public Integer getDNI() {
		return DNI;
	}

	public Integer getEdad(LocalDate fechaNacimiento) {
		return (int) fechaNacimiento.until(LocalDate.now(), ChronoUnit.YEARS);
	}

	@Override
	public String toString() {
		return "Usuario [nombre=" + getNombre() + ", alias=" + getAlias() + ", saldo=" + getSaldo()
				+ ", fechaNacimiento=" + getFechaNacimiento() + ", DNI=" + getDNI() + "Edad= "
				+ getEdad(fechaNacimiento) + "]";
	}

}
