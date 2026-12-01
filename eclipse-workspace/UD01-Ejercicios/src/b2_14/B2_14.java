package b2_14;

public class B2_14 {
	public static void main(String[] args) {
		Integer vidas=3;
		Integer puntos=100;
		System.out.println("Comienzas con "+vidas+" vidas y "+puntos+" puntos.");
		puntos+=50;
		System.out.println("Has ganado 50 puntos.");
		puntos-=20;
		System.out.println("Has perdido 20 puntos.");
		System.out.println("Has ganado 1 vida y ahora tienes "+(++vidas)+" vidas.");
		System.out.println("Has perdido 1 vida y ahora tienes "+(--vidas)+" vidas.");
		System.out.println("Al final, tienes "+puntos+" puntos y "+vidas+" vidas.");
}}
