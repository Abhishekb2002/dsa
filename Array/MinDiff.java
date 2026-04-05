package Array;

import java.util.Arrays;

// Array: 3   8   15   17
//         |   |    |    |
// Diff:   5   7    2

// Minimum difference:

// 2

public class MinDiff {

  public static void main(String[] args) {

    int arr[] = { 3, 8, 15, 17 };

    Arrays.sort(arr);

    int min = Integer.MAX_VALUE;

    for (int i = 0; i < arr.length - 1; i++) {

      int diff = arr[i + 1] - arr[i];

      if (diff < min)
        min = diff;
    }

    System.out.println("Min Difference = " + min);
  }
}