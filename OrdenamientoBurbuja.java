/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Arrays;
/**
 *
 * @author Juan Francisco
 */
public class OrdenamientoBurbuja {
    private static int pasadas = 0;
    private static int comparaciones = 0;
    private static int intercambios = 0;

    public static void ordenamientoBurbuja(int[] arreglo) {
        pasadas = 0;
        comparaciones = 0;
        intercambios = 0;
        int n = arreglo.length;

        for (int i = 0; i < n - 1; i++) {
            pasadas++;
            for (int j = 0; j < n - 1; j++) {
                comparaciones++;
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    intercambios++;
                }
            }
        }
    }

    public static void ordenamientoBurbujaMejorado(int[] arreglo) {
        pasadas = 0;
        comparaciones = 0;
        intercambios = 0;
        int n = arreglo.length;
        boolean huboIntercambio;

        for (int i = 0; i < n - 1; i++) {
            pasadas++;
            huboIntercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                comparaciones++;
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    intercambios++;
                    huboIntercambio = true;
                }
            }

            if (!huboIntercambio) {
                break;
            }
        }
    }

    public static void ejecutarPrueba(String titulo, int[] datos) {
        System.out.println("=== " + titulo + " ===");
        System.out.println("Arreglo inicial:  " + Arrays.toString(datos));

        int[] copiaNormal = Arrays.copyOf(datos, datos.length);
        ordenamientoBurbuja(copiaNormal);
        System.out.println("Burbuja normal:   " + Arrays.toString(copiaNormal)
                + " -> Pasadas: " + pasadas
                + " | Comparaciones: " + comparaciones
                + " | Intercambios: " + intercambios);

        int[] copiaMejorado = Arrays.copyOf(datos, datos.length);
        ordenamientoBurbujaMejorado(copiaMejorado);
        System.out.println("Burbuja mejorado: " + Arrays.toString(copiaMejorado)
                + " -> Pasadas: " + pasadas
                + " | Comparaciones: " + comparaciones
                + " | Intercambios: " + intercambios);
        System.out.println();
    }

    public static void main(String[] args) {
        int[] desordenado = {64, 34, 25, 12, 22, 11, 90, 5};
        int[] parcialmenteOrdenado = {1, 2, 3, 4, 5, 6, 8, 7};
        int[] yaOrdenado = {1, 2, 3, 4, 5, 6, 7, 8};

        ejecutarPrueba("Prueba 1: Arreglo desordenado", desordenado);
        ejecutarPrueba("Prueba 2: Arreglo parcialmente ordenado", parcialmenteOrdenado);
        ejecutarPrueba("Prueba 3: Arreglo ya ordenado", yaOrdenado);
    }
}
