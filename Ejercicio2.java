//Dados 10 números, se pide obtener en número menor y mayor

import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero 1: ");
        int num = sc.nextInt();

        int mayor = num;
        int menor = num;

        for (int i = 2; i <= 10; i++) {

            System.out.print("Ingrese numero: ");
            num = sc.nextInt();

            if (num > mayor) {
                mayor = num;
            }

            if (num < menor) {
                menor = num;
            }

        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);

    }
}