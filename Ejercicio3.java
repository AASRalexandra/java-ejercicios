import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int divisor;

        System.out.print("Ingrese divisor: ");
        divisor = sc.nextInt();

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese numero: ");
            int num = sc.nextInt();

            if (num % divisor == 0) {
                System.out.println(num + " es multiplo de " + divisor);
            }

        }

    }
}