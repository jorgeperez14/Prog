package b3_06;

import java.util.Scanner;

public class B3_06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la primera distancia (en milímetros): ");
        Double milimetros = sc.nextDouble();

        System.out.print("Introduce la segunda distancia (en centímetros): ");
        Double centimetros = sc.nextDouble();

        System.out.print("Introduce la tercera distancia (en metros): ");
        Double metros = sc.nextDouble();

        Double sumaTotalCm = (milimetros / 10.0) + centimetros + (metros * 100.0);

        System.out.println("La suma total de las tres distancias es: " + sumaTotalCm + " cm");

        sc.close();
    }
}