package b3_07;
import java.util.Scanner;

public class B3_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el número de entradas infantiles: ");
        Integer entradasInfantiles = sc.nextInt();

        System.out.print("Introduce el número de entradas de adultos: ");
        Integer entradasAdultos = sc.nextInt();

        Double precioInfantil = 15.50;
        Double precioAdulto = 20.00;

        Double total = (entradasInfantiles * precioInfantil) + (entradasAdultos * precioAdulto);

        if (total >= 100.0) {
            total = total * 0.95;
        }

        System.out.println("El importe total a cobrar es: " + total + "€");

        sc.close();
    }
}