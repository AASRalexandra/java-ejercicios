import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numeros[] = new int[10];

        for (int i = 0; i < 10; i++) {

            System.out.print("Ingrese numero: ");
            numeros[i] = sc.nextInt();

        }

        System.out.print("Numero a buscar: ");
        int buscado = sc.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < 10; i++) {

            if (numeros[i] == buscado) {

                System.out.println("Numero encontrado");
                System.out.println("Posicion: " + i);

                encontrado = true;
            }

        }

        if (!encontrado) {
            System.out.println("Numero no encontrado");
        }

    }
}