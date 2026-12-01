package b2_8;
import java.util.*;
public class B2_8 {
	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Dime el número de productos.");
	Integer p=sc.nextInt();
	System.out.println("Dime la capacidad de cada caja.");
	Integer c=sc.nextInt();
	Integer total= Math.ceilDiv(p, c);
	System.out.println("Hacen falta un total de "+total+" cajas.");
	sc.close();
	}
}
