package tipo;

import java.util.Collections;

public class Posicion {
	private Double x;
	private Double y;
	private Double z;

	public Posicion(Double x, Double y, Double z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public Double getX() {
		return x;
	}

	public void setX(Double x) {
		this.x = x;
	}

	public Double getY() {
		return y;
	}

	public void setY(Double y) {
		this.y = y;
	}

	public Double getZ() {
		return z;
	}

	public void setZ(Double z) {
		this.z = z;
	}

	@Override
	public String toString() {
		return "Posicion (" + getX() + ", " + getY() + ", " + getZ() + ")";
	}

	public Double distanciaAlOrigen() {
		return (Math.sqrt(this.getX() * this.getX() + this.getY() * this.getY() + this.getZ() * this.getZ()));
	}

	public Double distaciaA(Posicion pos) {
		Double x2 = pos.getX();
		Double y2 = pos.getY();
		Double z2 = pos.getZ();
		Double v1 = x2 - this.getX();
		Double v2 = y2 - this.getY();
		Double v3 = z2 - this.getZ();
		Double dist = Math.sqrt(v1 * v1 + v2 * v2 + v3 * v3);
		return dist;
	}
}