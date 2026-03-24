package ejercicio8;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tamaño del arreglo: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] datos = new String[n];

        System.out.println("Ingrese los elementos del arreglo:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + i + ": ");
            datos[i] = sc.nextLine();
        }

        System.out.print("Ingrese índice i: ");
        int i = sc.nextInt();

        System.out.print("Ingrese índice j: ");
        int j = sc.nextInt();

        System.out.println("\nArreglo original: " + Arrays.toString(datos));

        Cambiador.swap(datos, i, j);

        System.out.println("Arreglo intercambiado: " + Arrays.toString(datos));

        sc.close();
    }
}
