package Array;

import java.util.*;

public class MergeArray {

  public static void merge(int a[], int[] b) {

  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int m = sc.nextInt();
    int n = sc.nextInt();

    int arr[] = new int[m + n];
    int arr2[] = new int[n];
    for (int i = 0; i < m; i++) {
      arr[i] = sc.nextInt();
    }
    for (int j = 0; j < n; j++) {
      arr2[j] = sc.nextInt();
    }

    int i = m - 1;
    int j = n - 1;
    int k = m + n - 1;

    while (i >= 0 && j >= 0) {

      if (arr[i] > arr2[j]) {
        arr[k] = arr[i];
        i--;
      } else {
        arr[k] = arr2[j];
        j--;
      }
      k--;
    }
    // while (j >= 0) {
    // arr[k] = arr2[j];
    // j--;
    // k--;
    // }
    for (int x : arr) {
      System.err.print(" " + x);
    }

  }

}
