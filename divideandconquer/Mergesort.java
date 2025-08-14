public class Mergesort {

    // Public entry point (optional convenience)
    public static void mergeSort(int[] arr) {
        if (arr == null || arr.length < 2) return; // already sorted
        mergeSort(arr, 0, arr.length - 1);
    }

    // Divide & Conquer: sort arr[si..ei]
    public static void mergeSort(int[] arr, int si, int ei) {
        // Base case: one element (or empty) is already sorted
        if (si >= ei) {
            return;
        }

        // 1) Divide: find the middle
        int mid = si + (ei - si) / 2;

        // 2) Conquer: recursively sort left half and right half
        mergeSort(arr, si, mid);
        mergeSort(arr, mid + 1, ei);

        // 3) Combine: merge two sorted halves
        merge(arr, si, mid, ei);
    }

    // Merge two sorted parts: arr[si..mid] and arr[mid+1..ei]
    public static void merge(int[] arr, int si, int mid, int ei) {
        int[] temp = new int[ei - si + 1]; // helper array
        int i = si;        // pointer for left half
        int j = mid + 1;   // pointer for right half
        int k = 0;         // pointer for temp

        // Merge until one side is exhausted
        while (i <= mid && j <= ei) {
            if (arr[i] <= arr[j]) {      // <= keeps sort stable
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy any leftovers from left half
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        // Copy any leftovers from right half
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        // Copy merged result back into original array
        for (int t = 0; t < temp.length; t++) {
            arr[si + t] = temp[t];
        }
    }

    // Utility to print arrays
    private static void printArray(int[] arr, String label) {
        System.out.print(label + ": ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        printArray(arr, "Before sorting");
        mergeSort(arr); // or mergeSort(arr, 0, arr.length - 1);
        printArray(arr, "After sorting");
    }
}
