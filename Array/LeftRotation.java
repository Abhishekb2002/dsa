package Array;

import java.util.Arrays;

// [3, 4, 5, 1, 2]
public class LeftRotation {

  public static void main(String[] args) {

    int arr[] = { 1, 2, 3, 4, 5 };
    int k = 2;

    int n = arr.length;

    int temp[] = new int[n];

    for (int i = 0; i < n; i++) {
      temp[i] = arr[(i + k) % n];
    }

    System.out.println(Arrays.toString(temp));
  }
}