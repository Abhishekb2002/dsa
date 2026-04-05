import java.util.*;

public class SubArrayGIvanSum {

  // [3,4]
  // [3,4,-7,1,3,3]
  // [1,3,3]
  // [3,3,1]    wrong approach 

  public static void ArrayX(int arr[], int K) {

    for (int i = 0; i < arr.length; i++) {

      for (int j = i + 1; j < arr.length - 1; j++) {
        if (arr[i] + arr[j] == K) {
          System.out.print("[" + arr[i] + "," + arr[j] + "]");

        }
        System.out.print("");

      }

    }

  }

  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);

    int N = sc.nextInt();
    int K = sc.nextInt();

    int arr[] = { 3, 4, -7, 1, 3, 3, 1, -4 };

    // int arr1[] = new int[N];

    // for (int i = 0; i <= N; i++) {
    // arr1[i] = sc.nextInt();
    // }
    ArrayX(arr, K);
  }

}
