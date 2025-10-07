/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sortingtask1;

/**
 *
 * @author LENOVO
 */
import java.util.Arrays;

public class SortingTask1 {

    // --- Bubble Sort ---
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        System.out.println("\n--- Tahapan Bubble Sort ---");
        System.out.println("Data Awal: " + Arrays.toString(arr));

        for (int i = 0; i < n - 1; i++) {
            System.out.println("Iterasi " + (i + 1));
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Tukar elemen
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            System.out.println("   Hasil setelah iterasi " + (i + 1) + ": " + Arrays.toString(arr));
        }
    }

    // --- Selection Sort ---
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        System.out.println("\n--- Tahapan Selection Sort ---");
        System.out.println("Data Awal: " + Arrays.toString(arr));

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Tukar elemen terkecil dengan elemen pada posisi i
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
            System.out.println("   Iterasi " + (i + 1) + ": Mencari elemen terkecil dan menukar dengan " + arr[i]);
            System.out.println("   Hasil: " + Arrays.toString(arr));
        }
    }

    // --- Insertion Sort ---
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        System.out.println("\n--- Tahapan Insertion Sort ---");
        System.out.println("Data Awal: " + Arrays.toString(arr));

        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;

            System.out.println("   Langkah " + i + ": Membandingkan " + key);
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
            System.out.println("   Hasil setelah menyisipkan " + key + ": " + Arrays.toString(arr));
        }
    }

    public static void main(String[] args) {
        int[] dataAngka = {66, 4, 84, 91, 100, 72, 70, 37, 61, 16, 64, 3, 25, 5, 9, 94, 59, 27, 78, 89};
        char[] dataHuruf = {'V', 'U', 'Z', 'G', 'D', 'H', 'B', 'P', 'F', 'K', 'S', 'J', 'W', 'N', 'T', 'M', 'I', 'R', 'Q', 'X', 'C', 'L', 'A', 'O', 'E', 'Y'};

        // Menggunakan Bubble Sort untuk angka
        int[] dataAngkaBubble = Arrays.copyOf(dataAngka, dataAngka.length);
        bubbleSort(dataAngkaBubble);
        System.out.println("Hasil akhir Bubble Sort (Angka): " + Arrays.toString(dataAngkaBubble));
        
        System.out.println("\n-------------------------------------------------");
        
        // Menggunakan Selection Sort untuk angka
        int[] dataAngkaSelection = Arrays.copyOf(dataAngka, dataAngka.length);
        selectionSort(dataAngkaSelection);
        System.out.println("Hasil akhir Selection Sort (Angka): " + Arrays.toString(dataAngkaSelection));

        System.out.println("\n-------------------------------------------------");
        
        // Menggunakan Insertion Sort untuk angka
        int[] dataAngkaInsertion = Arrays.copyOf(dataAngka, dataAngka.length);
        insertionSort(dataAngkaInsertion);
        System.out.println("Hasil akhir Insertion Sort (Angka): " + Arrays.toString(dataAngkaInsertion));

        System.out.println("\n-------------------------------------------------");

        // Untuk data huruf, kita bisa menggunakan algoritma yang sama
        // Contoh: Bubble Sort untuk huruf
        char[] dataHurufCopy = Arrays.copyOf(dataHuruf, dataHuruf.length);
        System.out.println("\n--- Bubble Sort untuk Huruf ---");
        System.out.println("Data Awal: " + Arrays.toString(dataHurufCopy));
        bubbleSortChar(dataHurufCopy);
        System.out.println("Hasil akhir Bubble Sort (Huruf): " + Arrays.toString(dataHurufCopy));
    }

    // Metode Bubble Sort khusus untuk array karakter
    public static void bubbleSortChar(char[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
