/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bubelsort;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author LENOVO
 */
public class Bubelsort {



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkan daftar angka, pisahkan dengan spasi:");
        String input = scanner.nextLine();
        int[] arr = Arrays.stream(input.split("\\s+"))
                          .mapToInt(Integer::parseInt)
                          .toArray();

        // Salin array untuk perbandingan
        int[] arrStandard = Arrays.copyOf(arr, arr.length);
        int[] arrOptimized = Arrays.copyOf(arr, arr.length);

        System.out.println("\nArray sebelum diurutkan: " + Arrays.toString(arr));

        System.out.println("\n--- Bubble Sort Standar ---");
        int[] statsStandard = bubbleSortStandard(arrStandard);
        System.out.println("Array sesudah diurutkan: " + Arrays.toString(arrStandard));
        System.out.println("Jumlah perbandingan: " + statsStandard[0]);
        System.out.println("Jumlah pertukaran: " + statsStandard[1]);

        System.out.println("\n--- Optimized Bubble Sort ---");
        int[] statsOptimized = bubbleSortOptimized(arrOptimized);
        System.out.println("Array sesudah diurutkan: " + Arrays.toString(arrOptimized));
        System.out.println("Jumlah perbandingan: " + statsOptimized[0]);
        System.out.println("Jumlah pertukaran: " + statsOptimized[1]);

        scanner.close();
    }

    // Bubble Sort Standar
    public static int[] bubbleSortStandard(int[] arr) {
        int n = arr.length;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    // Pertukaran
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
        }
        return new int[]{comparisons, swaps};
    }

    // Optimized Bubble Sort
    public static int[] bubbleSortOptimized(int[] arr) {
        int n = arr.length;
        int comparisons = 0;
        int swaps = 0;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    // Pertukaran
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            // Hentikan jika tidak ada pertukaran pada iterasi ini
            if (!swapped) {
                break;
            }
        }
        return new int[]{comparisons, swaps};
    }

    
}
