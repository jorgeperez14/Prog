package tipo;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

import tipo.Uso;

public class Caballo {
	private final String name;
	private Uso uso;
	private final LocalDate fechaNacimiento;
	private Sex sexo;
	private Integer velocidad;

	public Caballo(String name, Uso uso, LocalDate fechaNacimiento, Sex sexo) {
		super();
		this.name = name;
		this.uso = uso;
		this.fechaNacimiento = fechaNacimiento;
		this.sexo = sexo;
	}

	public String getName() {
		return name;
	}

	public Uso getUso() {
		return uso;
	}

	public void setUso(Uso uso) {

		this.uso = uso;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public Sex getSexo() {
		return sexo;
	}

	public void setSexo(Sex sexo) {
		this.sexo = sexo;
	}

	public Integer getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(Integer velocidad) {
		this.velocidad = velocidad;
	}

	@Override
	public String toString() {
		return "Caballo [name=" + name + ", uso=" + uso + ", fechaNacimiento=" + fechaNacimiento + ", sexo=" + sexo
				+ "edad=" + getEdad(fechaNacimiento) + "]";
	}

	public Integer getEdad(LocalDate fechaNacimiento) {
		return (int) fechaNacimiento.until(LocalDate.now(), ChronoUnit.YEARS);
	}
}
