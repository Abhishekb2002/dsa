package Array;

import java.util.*;

// Input:
// arr = [3, 4, -7, 1, 3, 3, 1, -4]
// target = 7
// Output:
// [3, 4]
// [3, 4, -7, 1, 3, 3]
// [1, 3, 3]
// [3, 3, 1]
public class SubArray {

  public static void main(String argfs[]) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine().replaceAll("[\\[\\],]", "");
    // String str = sc.nextLine().replaceAll("[\\[\\]]", "");

    int target = sc.nextInt();

    String[] strarr = str.split("\\s+");
    // String[] strarr = str.split(",");

    int[] arr = new int[strarr.length];
    for (int i = 0; i < strarr.length; i++) {
      arr[i] = Integer.parseInt(strarr[i]);
      // arr[i] = Integer.parseInt(strarr[i].trim());
    }
    for (int i = 0; i < strarr.length; i++) {

      int sum = 0;
      for (int j = i; j < strarr.length; j++) {

        sum += arr[j];
        if (target == sum) {
          System.out.print("[");

          for (int k = i; k <= j; k++) {
            System.out.print(arr[k]);
            if (k < j) {
              System.out.print(",");
            }
          }
          System.out.println("]");

        }

        // int n = sc.nextInt();

        // int[] arr = new int[n];
        // for(int i=0; i<arr.length; i++)
        // {
        // arr[i]=sc.nextInt();
        // }

      }

    }
  }
}