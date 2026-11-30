/** @author Oyola Castro  Jeremy Matias */
package ejerciciosensayo3arreglosmatrices;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[12];
        int numero;

        for (int i = 0; i < 12; i++) {
            do {
                System.out.print("Ingrese un numero positivo para la posicion " + i + ": ");
                numero = sc.nextInt();
            } while (numero <= 0);

            numeros[i] = numero + i;
        }

        System.out.println("\n--- Arreglo final ---");
        for (int i = 0; i < 12; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
    }
}