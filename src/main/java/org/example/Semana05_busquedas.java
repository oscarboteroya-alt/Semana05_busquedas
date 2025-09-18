package org.example;
import java.util.Arrays;
import java.util.Random;

public class Semana05_busquedas {

    public static void main(String[] args) {
        Random random = new Random();

        // NUMEROS ALEATORIOS
        int[] arr = new int[20];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100) + 1; // valores de 1 a 100
        }

        //  Arreglo para la búsqueda binaria
        Arrays.sort(arr);

        System.out.println("Arreglo ordenado: " + Arrays.toString(arr));

        // NUMERO QUE ESTE Y QUE NO ESTE
        int valorExistente = arr[10]; // uno que sí está (posición 10)
        int valorNoExistente = 101;   // uno que no está (fuera del rango)

        // BUSQUEDA LINEAL
        System.out.println("\n--- BÚSQUEDA LINEAL ---");
        busquedaLineal(arr, valorExistente);
        busquedaLineal(arr, valorNoExistente);

        // BUSQUEDA BINARIA
        System.out.println("\n--- BÚSQUEDA BINARIA ---");
        busquedaBinaria(arr, valorExistente);
        busquedaBinaria(arr, valorNoExistente);
    }

    public static void busquedaLineal(int[] arr, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == valor) {
                System.out.println("Valor " + valor + " encontrado en la posición " + i +
                        " con " + comparaciones + " comparaciones.");
                return;
            }
        }
        System.out.println("Valor " + valor + " NO encontrado con " + comparaciones + " comparaciones.");
    }

    public static void busquedaBinaria(int[] arr, int valor) {
        int comparaciones = 0;
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            comparaciones++;
            int medio = (inicio + fin) / 2;

            if (arr[medio] == valor) {
                System.out.println("Valor " + valor + " encontrado en la posición " + medio +
                        " con " + comparaciones + " comparaciones.");
                return;
            } else if (arr[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        System.out.println("Valor " + valor + " NO encontrado con " + comparaciones + " comparaciones.");
    }
}