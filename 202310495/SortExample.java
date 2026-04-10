import java.util.Arrays;

public class SortExample {

    public static void main(String[] args) {
        // Unsorted arrays
        Integer[] array1 = {12, 13, 24, 10, 3, 6, 90, 70};
        int[] array2 = {2, 6, 3, 5, 1};

        // Sort the first array using quick sort
        quickSort(array1, 0, array1.length - 1);

        // Verify the sorted first array
        System.out.println(Arrays.toString(array1));

        // Sort the second array using merge sort
        mergeSort(array2, array2.length);

        // Verify the sorted second array
        System.out.println(Arrays.toString(array2));
    }

    public static void quickSort(Integer[] arr, int low, int high) {
        // Check for null or empty array
        if (arr == null || arr.length == 0) {
            return;
        }

        if (low >= high) {
            return;
        }

        // Get the pivot element from the middle of the list
        int middle = low + (high - low) / 2;
        int pivot = arr[middle];

        // Make left < pivot and right > pivot
        int i = low;
        int j = high;

        while (i <= j) {
            while (arr[i] < pivot) {
                i++;
            }

            while (arr[j] > pivot) {
                j--;
            }

            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        if (low < j) {
            quickSort(arr, low, j);
        }

        if (high > i) {
            quickSort(arr, i, high);
        }
    }

    public static void swap(Integer[] array, int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }

    public static void mergeSort(int[] a, int n) {
        if (n < 2) {
            return;
        }

        int mid = n / 2;
        int[] leftArray = new int[mid];
        int[] rightArray = new int[n - mid];

        for (int i = 0; i < mid; i++) {
            leftArray[i] = a[i];
        }

        for (int i = mid; i < n; i++) {
            rightArray[i - mid] = a[i];
        }

        mergeSort(leftArray, mid);
        mergeSort(rightArray, n - mid);
        merge(a, leftArray, rightArray, mid, n - mid);
    }

    public static void merge(int[] a, int[] leftArray, int[] rightArray, int left, int right) {
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left && j < right) {
            if (leftArray[i] <= rightArray[j]) {
                a[k++] = leftArray[i++];
            } else {
                a[k++] = rightArray[j++];
            }
        }

        while (i < left) {
            a[k++] = leftArray[i++];
        }

        while (j < right) {
            a[k++] = rightArray[j++];
        }
    }

    private static boolean isSorted(int[] x) {
        for (int i = 0; i < x.length - 1; i++) {
            if (x[i] > x[i + 1]) {
                return false;
            }
        }

        return true;
    }
}