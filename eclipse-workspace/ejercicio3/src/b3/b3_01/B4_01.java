package b3_01;

import java.util.Scanner;

public class B4_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un numero entre 0 y 9999.");
		Integer n1 = sc.nextInt();
		Boolean esCapicua =null;
		if (n1>=9) {
			esCapicua=true;
		}else if(n1>=10&&n1<=99) {
			Integer unidades = n1%10;
			Integer decenas = n1/10;
			if (unidades==decenas) {
				esCapicua=true;
			}
		}else if(n1>=100&&n1<=999) {
			Integer unidades=n1%10;
			Integer decenas =(n1/10)%10;
			Integer centenas =n1/100;
			if ((unidades==centenas) ||(unidades==centenas==(decenas==unidades))) {
				esCapicua=true;
			}
		}else if(n1>=1000&&n1<=9999) {
			Integer unidades=n1%10;
			Integer decenas =(n1/10)%10;
			Integer centenas =(n1/100)%10;
			Integer millares =n1/1000;
			if ((unidades==centenas)&&(millares==decenas) ||((unidades==millares)&&(centenas==decenas))||((unidades==millares)==(centenas==decenas))) {
				esCapicua=true;
		}}
		System.out.println(esCapicua);
		sc.close();
	}
}
