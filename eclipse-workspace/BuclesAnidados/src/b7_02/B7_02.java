package b7_02;

import java.util.Scanner;

public class B7_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero de filas y columnas.");
        Integer filas = sc.nextInt();
        Integer columnas = sc.nextInt();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (i == 0 || i == (filas - 1) || j == 0 || j == (columnas - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}