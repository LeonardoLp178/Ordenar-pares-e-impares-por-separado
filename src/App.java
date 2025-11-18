import java.util.Arrays;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de numeros: ");
        int n = scanner.nextInt();

        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        int countPares = 0, countImpares = 0;
        for (int num : numeros) {
            if (num % 2 == 0) {
                countPares++;
            } else {
                countImpares++;
            }
        }

        int[] pares = new int[countPares];
        int[] impares = new int[countImpares];
        int indexPar = 0, indexImpar = 0;

        for (int num : numeros) {
            if (num % 2 == 0) {
                pares[indexPar++] = num;
            } else {
                impares[indexImpar++] = num;
            }
        }
        SelectionSort.selectionSort(pares);
        SelectionSort.selectionSort(impares);

        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(numeros));

        System.out.println("Arreglo de pares ordenado:");
        System.out.println(Arrays.toString(pares));

        System.out.println("Arreglo de impares ordenado:");
        System.out.println(Arrays.toString(impares));

        scanner.close();
    }
}
