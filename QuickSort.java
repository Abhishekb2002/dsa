public class QuickSort {

  public static void quickSort(int[] arr, int start, int end) {

    if (start >= end) {
      return; // base condition
    }

    int idx = partition(arr, start, end);

    quickSort(arr, start, idx - 1); // sort left part
    quickSort(arr, idx + 1, end); // sort right part
  }

  public static int partition(int[] arr, int start, int end) {

    int pivot = arr[end]; // choose last element as pivot
    int i = start - 1;

    for (int j = start; j < end; j++) {

      if (arr[j] < pivot) {
        i++;

        // swap arr[i] and arr[j]
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
      }
    }

    // place pivot at correct position
    int temp = arr[i + 1];
    arr[i + 1] = arr[end];
    arr[end] = temp;

    return i + 1; // return pivot index (idx)
  }

  public static void main(String[] args) {

    int[] arr = { 10, 7, 8, 9, 1, 5 };

    System.out.println("Before Sorting:");
    for (int num : arr) {
      System.out.print(num + " ");
    }

    quickSort(arr, 0, arr.length - 1);

    System.out.println("\nAfter Sorting:");
    for (int num : arr) {
      System.out.print(num + " ");
    }
  }
}