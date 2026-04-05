package March;
// package March6;

import java.util.*;

// 1 2 3
// 3
// Meaning:

// Array → [1,2,3]

// Target sum k → 3

// [1,2]
// [3]
// Final Output
// 2

public class Subarray {

  public static int subarraySumBruteForce(int[] arr, int k) {
    int count = 0;
    int n = arr.length;

    // Check all subarrays
    for (int start = 0; start < n; start++) {
      int sum = 0;
      for (int end = start; end < n; end++) {
        sum += arr[end];
        if (sum == k) {
          count++;
        }
      }
    }

    return count;
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    String inputLine = scanner.nextLine();
    String[] inputStrings = inputLine.trim().split("\\s+");

    int[] arr = new int[inputStrings.length];
    for (int i = 0; i < inputStrings.length; i++) {
      arr[i] = Integer.parseInt(inputStrings[i]);
    }

    int k = scanner.nextInt();

    int result = subarraySumBruteForce(arr, k);
    System.out.println(result);

    scanner.close();
  }
}