package March;

import java.util.*;

// 1 3 -1 -3 5 3 6 7
// 3
// So:
// arr = [1, 3, -1, -3, 5, 3, 6, 7]
// k = 3
// n = 8
// 3 3 5 5 6 7
// Array:  1  3  -1  -3  5  3  6  7
// Window: [1  3  -1] → 3
//         [3  -1  -3] → 3
//            [-1  -3  5] → 5
//               [-3  5  3] → 5
//                  [5  3  6] → 6
//                     [3  6  7] → 7

public class SubArray3 {
  public static void bruteForceMax(int[] arr, int k) {
    int n = arr.length;
    int[] result = new int[n - k + 1];

    for (int i = 0; i <= n - k; i++) {
      int maxVal = arr[i];
      for (int j = i; j < i + k; j++) {
        if (arr[j] > maxVal) {
          maxVal = arr[j];
        }
      }
      result[i] = maxVal;
    }

    // Print result
    for (int val : result) {
      System.out.print(val + " ");
    }
    System.out.println();
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String[] input = sc.nextLine().split(" ");
    int[] arr = new int[input.length];
    for (int i = 0; i < input.length; i++) {
      arr[i] = Integer.parseInt(input[i]);
    }
    int k = sc.nextInt();
    bruteForceMax(arr, k);
    sc.close();
  }
}