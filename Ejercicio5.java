import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A[][] = new int[3][3];
        int B[][] = new int[3][3];
        int suma[][] = new int[3][3];
        int producto[][] = new int[3][3];

        System.out.println("MATRIZ A");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Ingrese valor: ");
                A[i][j] = sc.nextInt();

            }

        }

        System.out.println("MATRIZ B");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Ingrese valor: ");
                B[i][j] = sc.nextInt();

            }

        }

        // SUMA DE MATRICES

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                suma[i][j] = A[i][j] + B[i][j];

            }

        }

        // PRODUCTO DE MATRICES

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                producto[i][j] = 0;

                for (int k = 0; k < 3; k++) {

                    producto[i][j] += A[i][k] * B[k][j];

                }

            }

        }

        System.out.println("SUMA:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(suma[i][j] + " ");

            }

            System.out.println();

        }

        System.out.println("PRODUCTO:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(producto[i][j] + " ");

            }

            System.out.println();

        }

    }
}