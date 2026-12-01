package b2_11;

import java.util.Scanner;

public class B2_11 {
	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Dime tu edad.");
	Byte e=sc.nextByte();
	System.out.println("¿Tienes carnet de conducir?(true o false)");
	Boolean c=sc.nextBoolean();
	System.out.println("¿Tienes sanciones de conducir?(true o false)");
	Boolean s=sc.nextBoolean();
	if (e>=18&&c==true&&s==false) {
		System.out.println("Puedes conducir sn problema");
	} else {
		System.out.println("No puedes conducir");
	}
	sc.close();
}}
