import java.util.Scanner;

public class Sortingmethod {

    // ===== BUBBLE SORT =====
    public static void bubbleSort(int[] arr) {
        
        int n = arr.length;
        int temp;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // ===== INSERTION SORT =====
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // ===== SELECTION SORT =====
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // ===== MERGE SORT =====
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) { arr[k] = L[i]; i++; }
            else               { arr[k] = R[j]; j++; }
            k++;
        }
        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }

    // ===== HELPER =====
    public static void cetakArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println();
    }

    public static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) copy[i] = arr[i];
        return copy;
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("       PROGRAM SORTING        ");
        System.out.println("==============================");

        Scanner input = new Scanner(System.in);
        System.out.print("Berapa angka yang ingin diurutkan? ");
        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        System.out.print("\nArray awal     : ");
        cetakArray(arr);
        System.out.println("------------------------------");

        int[] arr1 = copyArray(arr);
        bubbleSort(arr1);
        System.out.print("Bubble Sort    : ");
        cetakArray(arr1);

        int[] arr2 = copyArray(arr);
        insertionSort(arr2);
        System.out.print("Insertion Sort : ");
        cetakArray(arr2);

        int[] arr3 = copyArray(arr);
        selectionSort(arr3);
        System.out.print("Selection Sort : ");
        cetakArray(arr3);

        int[] arr4 = copyArray(arr);
        mergeSort(arr4, 0, arr4.length - 1);
        System.out.print("Merge Sort     : ");
        cetakArray(arr4);

        System.out.println("==============================");
        input.close();
    }
}