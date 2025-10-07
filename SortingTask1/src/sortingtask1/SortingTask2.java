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

public class SortingTask2 {

    // --- Merge Sort ---
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // --- Quick Sort ---
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // --- Shell Sort ---
    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i += 1) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
        }
    }

    // --- Radix Sort ---
    public static void radixSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSort(arr, exp);
        }
    }

    private static void countSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);

        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        for (int i = 0; i < n; i++) arr[i] = output[i];
    }
    
    public static void main(String[] args) {
        int[] dataAngkaTugas1 = {66, 4, 84, 91, 100, 72, 70, 37, 61, 16, 64, 3, 25, 5, 9, 94, 59, 27, 78, 89};
        int[] dataAngkaTugas2 = {194, 691, 869, 224, 931, 591, 794, 18, 180, 287, 352, 441, 573, 429, 857};

        // Merge Sort
        int[] mergeArr = Arrays.copyOf(dataAngkaTugas1, dataAngkaTugas1.length);
        System.out.println("--- Hasil Merge Sort ---");
        System.out.println("Data Awal: " + Arrays.toString(mergeArr));
        mergeSort(mergeArr, 0, mergeArr.length - 1);
        System.out.println("Data Terurut: " + Arrays.toString(mergeArr));
        
        System.out.println("\n-------------------------------------------------");
        
        // Quick Sort
        int[] quickArr = Arrays.copyOf(dataAngkaTugas1, dataAngkaTugas1.length);
        System.out.println("--- Hasil Quick Sort ---");
        System.out.println("Data Awal: " + Arrays.toString(quickArr));
        quickSort(quickArr, 0, quickArr.length - 1);
        System.out.println("Data Terurut: " + Arrays.toString(quickArr));

        System.out.println("\n-------------------------------------------------");

        // Shell Sort
        int[] shellArr = Arrays.copyOf(dataAngkaTugas1, dataAngkaTugas1.length);
        System.out.println("--- Hasil Shell Sort ---");
        System.out.println("Data Awal: " + Arrays.toString(shellArr));
        shellSort(shellArr);
        System.out.println("Data Terurut: " + Arrays.toString(shellArr));

        System.out.println("\n-------------------------------------------------");

        // Radix Sort
        int[] radixArr = Arrays.copyOf(dataAngkaTugas2, dataAngkaTugas2.length);
        System.out.println("--- Hasil Radix Sort ---");
        System.out.println("Data Awal: " + Arrays.toString(radixArr));
        radixSort(radixArr);
        System.out.println("Data Terurut: " + Arrays.toString(radixArr));
    }
}
