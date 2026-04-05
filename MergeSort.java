// Divide and conquer algorithm 
//  also recursive function
//  find mid 
//  12 31 35 | 8 32 17 
//    /         \
// 12 31 | 35      8  32 | 17 
//
//  sort nd backtrack 
//  sort and backtrack

public class MergeSort {
  public static void sort(int arr[], int start, int end) {

    if (start >= end) {
      return; // base case
    }

    int mid = start + (end - start) / 2;

    // Divide (recursive calls)
    sort(arr, start, mid); // left half
    sort(arr, mid + 1, end); // right half

    // Conquer (merge both halves)
    merge(arr, start, mid, end);
  }

  public static void merge(int arr[], int start, int mid, int end) {

    int temp[] = new int[end - start + 1];

    int i = start; // left pointer
    int j = mid + 1; // right pointer
    int k = 0;

    // Compare and merge
    while (i <= mid && j <= end) {
      if (arr[i] <= arr[j]) {
        temp[k++] = arr[i++];
      } else {
        temp[k++] = arr[j++];
      }
    }

    // Remaining elements (left side)
    while (i <= mid) {
      temp[k++] = arr[i++];
    }

    // Remaining elements (right side)
    while (j <= end) {
      temp[k++] = arr[j++];
    }

    // Copy back to original array (backtracking step)
    for (int x = 0; x < temp.length; x++) {
      arr[start + x] = temp[x];
    }
  }

  public static void main(String args[]) {

    int arr[] = { 12, 31, 35, 8, 32, 17 };

    sort(arr, 0, arr.length - 1);

    for (int i : arr) {
      System.out.print(i + " ");
    }
  }
}