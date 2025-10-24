package utilities;

import shapes.Shape;
import java.util.Comparator;

public class SortingAlgorithms {

    // Bubble Sort
    public static void bubbleSort(Shape[] arr, Comparator<Shape> comp) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (compare(arr[j], arr[j+1], comp) > 0) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    // Selection Sort
    public static void selectionSort(Shape[] arr, Comparator<Shape> comp) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (compare(arr[j], arr[minIdx], comp) < 0) {
                    minIdx = j;
                }
            }
            swap(arr, i, minIdx);
        }
    }

    // Insertion Sort
    public static void insertionSort(Shape[] arr, Comparator<Shape> comp) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Shape key = arr[i];
            int j = i - 1;

            while (j >= 0 && compare(arr[j], key, comp) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Quick Sort
    public static void quickSort(Shape[] arr, Comparator<Shape> comp) {
        quickSortHelper(arr, 0, arr.length - 1, comp);
    }

    private static void quickSortHelper(Shape[] arr, int low, int high, Comparator<Shape> comp) {
        if (low < high) {
            int pi = partition(arr, low, high, comp);
            quickSortHelper(arr, low, pi - 1, comp);
            quickSortHelper(arr, pi + 1, high, comp);
        }
    }

    private static int partition(Shape[] arr, int low, int high, Comparator<Shape> comp) {
        Shape pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compare(arr[j], pivot, comp) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // Merge Sort
    public static void mergeSort(Shape[] arr, Comparator<Shape> comp) {
        if (arr.length < 2) return;
        mergeSortHelper(arr, 0, arr.length - 1, comp);
    }

    private static void mergeSortHelper(Shape[] arr, int left, int right, Comparator<Shape> comp) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortHelper(arr, left, mid, comp);
            mergeSortHelper(arr, mid + 1, right, comp);
            merge(arr, left, mid, right, comp);
        }
    }

    private static void merge(Shape[] arr, int left, int mid, int right, Comparator<Shape> comp) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Shape[] leftArr = new Shape[n1];
        Shape[] rightArr = new Shape[n2];

        System.arraycopy(arr, left, leftArr, 0, n1);
        System.arraycopy(arr, mid + 1, rightArr, 0, n2);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (compare(leftArr[i], rightArr[j], comp) <= 0) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        while (i < n1) arr[k++] = leftArr[i++];
        while (j < n2) arr[k++] = rightArr[j++];
    }

    // Utility methods

    private static int compare(Shape s1, Shape s2, Comparator<Shape> comp) {
        if (comp != null) {
            return comp.compare(s1, s2);
        } else {
            return s1.compareTo(s2);
        }
    }

    private static void swap(Shape[] arr, int i, int j) {
        Shape temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
