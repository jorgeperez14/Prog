package tests;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import tipo.Caballo;
import tipo.Persona;
import tipo.Posicion;
import tipo.Sexo;
import tipo.Uso;
import tipo.Sex;

public class Test_Persona {
	public static void main(String[] args) {
		Persona p1 = new Persona("Jorge", 19, 70.0, Sexo.HOMBRE);
		Persona p2 = new Persona("Cristina", 21, 70.0, Sexo.MUJER);
		List<Persona> lis = new ArrayList<Persona>();
		lis.add(p2);
		lis.add(p1);
		System.out.println(filtraPorSexo(lis, Sexo.MUJER));
		Caballo c1 = new Caballo("Manolo", Uso.CARRERA, LocalDate.of(2007, 1, 14), Sex.CABALLO);
		System.out.println(c1);
		Posicion pos1 = new Posicion(5.0, 7.8, 4.1);
		Posicion pos2 = new Posicion(5.0, 7.8, 4.1);
		System.out.println(pos1);
		System.out.println(pos1.distaciaA(pos2));
	}

	public static List<Persona> filtraPorSexo(List<Persona> lis, Sexo sexo) {
		List<Persona> aux = new ArrayList<Persona>();
		for (Persona persona : lis) {
			if (sexo == persona.getSexo()) {
				aux.add(persona);
			}
		}
		return aux;
	}

}
